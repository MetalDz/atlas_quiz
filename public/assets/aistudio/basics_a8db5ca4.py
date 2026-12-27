"""Python 3 • Run with python basics.py. No external modules or files."""
from decimal import Decimal as D, ROUND_HALF_UP
import sqlite3
db = sqlite3.connect(':memory:')
db.execute('PRAGMA foreign_keys=ON')
db.executescript("""
CREATE TABLE docs(id TEXT PRIMARY KEY);
CREATE TABLE lines(doc TEXT NOT NULL REFERENCES docs(id),seq INTEGER,
 account TEXT,dr INTEGER NOT NULL,cr INTEGER NOT NULL,
 CHECK((dr>0 AND cr=0) OR (cr>0 AND dr=0)),PRIMARY KEY(doc,seq));
""")
amount = (D('3')*D('19.90')).quantize(D('.01'), rounding=ROUND_HALF_UP)
cents = int(amount*100)
def post(ref,credit):
    with db:
        db.execute('INSERT INTO docs VALUES(?)',(ref,))
        db.executemany('INSERT INTO lines VALUES(?,?,?,?,?)',
                       [(ref,1,'AR',cents,0),(ref,2,'Sales',0,credit)])
        if db.execute('SELECT doc,SUM(dr-cr) FROM lines GROUP BY doc HAVING SUM(dr-cr)<>0').fetchall():
            raise ValueError('Unbalanced journal')
post('J1',cents)
try:
    post('J2',cents-1)
except ValueError:
    print('J2 rejected and rolled back')
print('J1 =',amount, db.execute('SELECT * FROM lines').fetchall())
assert db.execute('SELECT COUNT(*) FROM docs').fetchone()[0] == 1
