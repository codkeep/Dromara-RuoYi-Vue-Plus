-- 会议管理菜单
-- 执行前请确认已存在会议表 oa_meeting / oa_meeting_attendee

SET @meeting_menu_id = (SELECT IFNULL(MAX(menu_id), 2000) + 1 FROM sys_menu);
SET @meeting_query_id = @meeting_menu_id + 1;
SET @meeting_add_id = @meeting_menu_id + 2;
SET @meeting_edit_id = @meeting_menu_id + 3;
SET @meeting_remove_id = @meeting_menu_id + 4;

INSERT INTO sys_menu (
  menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type,
  visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark
)
SELECT
  @meeting_menu_id, '会议管理', 1, 12, 'meeting', 'system/meeting/index', '', 1, 0, 'C',
  '0', '0', 'system:meeting:list', 'date', 103, 1, NOW(), NULL, NULL, '会议管理菜单'
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE perms = 'system:meeting:list'
);

INSERT INTO sys_menu (
  menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type,
  visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark
)
SELECT
  @meeting_query_id, '会议查询', @meeting_menu_id, 1, '', '', '', 1, 0, 'F',
  '0', '0', 'system:meeting:query', '#', 103, 1, NOW(), NULL, NULL, ''
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE perms = 'system:meeting:query'
);

INSERT INTO sys_menu (
  menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type,
  visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark
)
SELECT
  @meeting_add_id, '会议新增', @meeting_menu_id, 2, '', '', '', 1, 0, 'F',
  '0', '0', 'system:meeting:add', '#', 103, 1, NOW(), NULL, NULL, ''
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE perms = 'system:meeting:add'
);

INSERT INTO sys_menu (
  menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type,
  visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark
)
SELECT
  @meeting_edit_id, '会议修改', @meeting_menu_id, 3, '', '', '', 1, 0, 'F',
  '0', '0', 'system:meeting:edit', '#', 103, 1, NOW(), NULL, NULL, ''
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE perms = 'system:meeting:edit'
);

INSERT INTO sys_menu (
  menu_id, menu_name, parent_id, order_num, path, component, query_param, is_frame, is_cache, menu_type,
  visible, status, perms, icon, create_dept, create_by, create_time, update_by, update_time, remark
)
SELECT
  @meeting_remove_id, '会议删除', @meeting_menu_id, 4, '', '', '', 1, 0, 'F',
  '0', '0', 'system:meeting:remove', '#', 103, 1, NOW(), NULL, NULL, ''
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE perms = 'system:meeting:remove'
);
