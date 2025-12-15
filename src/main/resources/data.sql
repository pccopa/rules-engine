-- AUTOASIGNAR
INSERT INTO RULE (ID, ACTION, EFFECT, ROLE, CHANNEL)
VALUES (1, 'AUTOASIGNAR', 'ALLOW', NULL, NULL);
INSERT INTO RULE_GROUP (ID, RULE_ID, OPERATOR)
VALUES (1, 1, 'AND');
INSERT INTO RULE_CONDITION (ID, RULE_GROUP_ID, ATTRIBUTE, OPERATOR, COMPARE_VALUE)
VALUES
    (1, 1, 'user.rol', 'EQUALS', 'ROL_ANALISTA'),
    (2, 1, 'case.estado', 'EQUALS', 'SIN_ASIGNAR');

-- RESPONDER A INTERNO
INSERT INTO RULE (ID, ACTION, EFFECT, ROLE, CHANNEL)
VALUES (2, 'RESPONDER', 'ALLOW', NULL, NULL);
INSERT INTO RULE_GROUP (ID, RULE_ID, OPERATOR)
VALUES (2, 2, 'AND');
INSERT INTO RULE_CONDITION (ID, RULE_GROUP_ID, ATTRIBUTE, OPERATOR, COMPARE_VALUE)
VALUES
    (3, 2, 'case.usuPropietarioRol', 'NOT_IN',
     'ROL_ANALISTA,ROL_AGENTE,ROL_SUPERVISOR'),

    (4, 2, 'case.estado', 'EQUALS', 'ASIGNADO'),

    (5, 2, 'case.usuPropietarioRol', 'EQUALS',
     '${user.rol}'),

    (6, 2, 'case.usuPropietario', 'EQUALS',
     '${user.codigo}');

-- RESPONDER A EXTERNO
INSERT INTO RULE (ID, ACTION, EFFECT, ROLE, CHANNEL)
VALUES (3, 'RESPONDER_EXTERNO', 'ALLOW', NULL, NULL);
INSERT INTO RULE_GROUP (ID, RULE_ID, OPERATOR)
VALUES (3, 3, 'AND');
INSERT INTO RULE_CONDITION (ID, RULE_GROUP_ID, ATTRIBUTE, OPERATOR, COMPARE_VALUE)
VALUES
    (7, 3, 'case.usuPropietarioRol', 'IN',
     'ROL_ANALISTA,ROL_AGENTE,ROL_SUPERVISOR'),

    (8, 3, 'case.estado', 'EQUALS', 'ASIGNADO'),

    (9, 3, 'case.usuPropietarioRol', 'EQUALS',
     '${user.rol}'),

    (10, 3, 'case.usuPropietario', 'EQUALS',
     '${user.codigo}');


-- RECLASIFICAR
INSERT INTO RULE (ID, ACTION, EFFECT, ROLE, CHANNEL)
VALUES (4, 'RECLASIFICAR', 'ALLOW', NULL, NULL);
INSERT INTO RULE_GROUP (ID, RULE_ID, OPERATOR)
VALUES (4, 4, 'AND');
INSERT INTO RULE_CONDITION (ID, RULE_GROUP_ID, ATTRIBUTE, OPERATOR, COMPARE_VALUE)
VALUES
    (11, 4, 'case.usuPropietarioRol', 'EQUALS', 'ROL_ANALISTA'),

    (12, 4, 'case.estado', 'EQUALS', 'ASIGNADO'),

    (13, 4, 'case.reclasificado', 'EQUALS', 'FALSE'),

    (14, 4, 'user.rol', 'EQUALS', 'ROL_ANALISTA'),

    (15, 4, 'case.usuPropietario', 'EQUALS',
     '${user.codigo}');

-- CERRAR CASO
INSERT INTO RULE (ID, ACTION, EFFECT, ROLE, CHANNEL)
VALUES (5, 'CERRAR', 'ALLOW', NULL, NULL);
INSERT INTO RULE_GROUP (ID, RULE_ID, OPERATOR)
VALUES (5, 5, 'AND');
INSERT INTO RULE_CONDITION (ID, RULE_GROUP_ID, ATTRIBUTE, OPERATOR, COMPARE_VALUE)
VALUES
    (16, 5, 'case.usuPropietarioRol', 'EQUALS',
     '${case.usuGeneradorRol}'),

    (17, 5, 'case.estado', 'EQUALS', 'ASIGNADO'),

    (18, 5, 'case.usuPropietarioRol', 'EQUALS',
     '${user.rol}'),

    (19, 5, 'case.usuPropietario', 'EQUALS',
     '${user.codigo}');

-- TRANSFERIR CASO PAS
INSERT INTO RULE (ID, ACTION, EFFECT, ROLE, CHANNEL)
VALUES (6, 'TRANSFERIR', 'ALLOW', NULL, NULL);
INSERT INTO RULE_GROUP (ID, RULE_ID, OPERATOR)
VALUES (6, 6, 'AND');
INSERT INTO RULE_CONDITION (ID, RULE_GROUP_ID, ATTRIBUTE, OPERATOR, COMPARE_VALUE)
VALUES
    (20, 6, 'user.rol', 'EQUALS', 'ROL_ANALISTA'),

    (21, 6, 'case.estado', 'EQUALS', 'ASIGNADO'),

    (22, 6, 'case.usuPropietarioRol', 'EQUALS',
     '${user.rol}'),

    (23, 6, 'case.usuPropietario', 'EQUALS',
     '${user.codigo}'),

    (24, 6, 'case.transferido', 'EQUALS', 'FALSE');
