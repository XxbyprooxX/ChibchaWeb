"""Convierte cada marco ``seq [try]`` de los diagramas de secuencia de un .qea en un Boundary de EA (rectángulo)
llamado «try»: la región interrumpible, como lo pide el profesor. Los catch siguen en su opt/alt.

Uso: python scripts/try_a_boundary.py <archivo.qea>
Antes de modificar copia el archivo a <archivo>.antes-try.qea. Es idempotente: si ya no hay marcos seq [try], no
cambia nada. Nunca se ejecuta sobre la v15.
"""
import shutil
import sqlite3
import sys

SEQ = 9


def marcos_try(con):
    return con.execute(
        "select o.Object_ID, o.ea_guid from t_object o join t_xref x on x.Client=o.ea_guid "
        "where o.Object_Type='InteractionFragment' and o.NType=? and x.Name='Partitions' "
        "and x.Description like '@PAR;Name=[try];%' and x.Description not like '%@PAR;%@PAR;%'", (SEQ,)).fetchall()


def convertir(ruta: str) -> int:
    if "v15" in ruta:
        raise SystemExit("La v15 es el respaldo: no se modifica.")
    con = sqlite3.connect(ruta)
    marcos = marcos_try(con)
    if not marcos:
        print("No hay marcos seq [try]: nada que cambiar.")
        return 0
    con.close()
    shutil.copyfile(ruta, ruta.replace(".qea", ".antes-try.qea"))
    con = sqlite3.connect(ruta)
    for oid, guid in marcos:
        con.execute("update t_object set Object_Type='Boundary', Name='try', NType=0, BorderStyle=3, PDATA1='1', "
                    "PDATA2='1', PDATA3='0' where Object_ID=?", (oid,))
        con.execute("delete from t_xref where Client=? and Name='Partitions'", (guid,))
        for did, estilo in con.execute("select Instance_ID, ObjectStyle from t_diagramobjects where Object_ID=?",
                                       (oid,)).fetchall():
            duid = (estilo or "").replace("InteractionFragmentDUID=", "DUID=").split(";")[0]
            con.execute("update t_diagramobjects set ObjectStyle=? where Instance_ID=?", (f"{duid};ImageID=0;", did))
    con.commit()
    if con.execute("pragma integrity_check").fetchone()[0] != "ok":
        raise SystemExit("integrity_check falló: restaure el respaldo .antes-try.qea")
    con.close()
    print(f"{len(marcos)} marcos seq [try] convertidos en Boundary «try».")
    return len(marcos)


if __name__ == "__main__":
    convertir(sys.argv[1])
