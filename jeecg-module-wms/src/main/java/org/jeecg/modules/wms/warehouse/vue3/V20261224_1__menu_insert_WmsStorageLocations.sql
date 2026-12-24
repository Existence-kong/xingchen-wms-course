-- 注意：该页面对应的前台目录为views/warehouse文件夹下
-- 如果你想更改到其他目录，请修改sql中component字段对应的值


INSERT INTO sys_permission(id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, description, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external) 
VALUES ('2026122404531660210', NULL, '储位表', '/warehouse/wmsStorageLocationsList', 'warehouse/WmsStorageLocationsList', NULL, NULL, 0, NULL, '1', 0.00, 0, NULL, 1, 0, 0, 0, 0, NULL, '1', 0, 0, 'admin', '2026-12-24 16:53:21', NULL, NULL, 0);

-- 权限控制sql
-- 新增
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('2026122404531660211', '2026122404531660210', '添加储位表', NULL, NULL, 0, NULL, NULL, 2, 'warehouse:wms_storage_locations:add', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-12-24 16:53:21', NULL, NULL, 0, 0, '1', 0);
-- 编辑
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('2026122404531660212', '2026122404531660210', '编辑储位表', NULL, NULL, 0, NULL, NULL, 2, 'warehouse:wms_storage_locations:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-12-24 16:53:21', NULL, NULL, 0, 0, '1', 0);
-- 删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('2026122404531660213', '2026122404531660210', '删除储位表', NULL, NULL, 0, NULL, NULL, 2, 'warehouse:wms_storage_locations:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-12-24 16:53:21', NULL, NULL, 0, 0, '1', 0);
-- 批量删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('2026122404531660214', '2026122404531660210', '批量删除储位表', NULL, NULL, 0, NULL, NULL, 2, 'warehouse:wms_storage_locations:deleteBatch', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-12-24 16:53:21', NULL, NULL, 0, 0, '1', 0);
-- 导出excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('2026122404531660215', '2026122404531660210', '导出excel_储位表', NULL, NULL, 0, NULL, NULL, 2, 'warehouse:wms_storage_locations:exportXls', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-12-24 16:53:21', NULL, NULL, 0, 0, '1', 0);
-- 导入excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('2026122404531660216', '2026122404531660210', '导入excel_储位表', NULL, NULL, 0, NULL, NULL, 2, 'warehouse:wms_storage_locations:importExcel', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-12-24 16:53:21', NULL, NULL, 0, 0, '1', 0);