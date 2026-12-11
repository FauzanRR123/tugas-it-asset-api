CREATE TABLE IT_ASSET (
                          ID NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          NAME VARCHAR2(100 CHAR) NOT NULL,
                          STATUS VARCHAR2(4 CHAR) NOT NULL,
                          CONSTRAINT CK_ASSET_STATUS CHECK (STATUS IN ('UP', 'DOWN'))
);