#修改密码
ALTER USER 'root'@'%' IDENTIFIED WITH mysql_native_password BY 'asdfghjkl';
#远程访问
UPDATE user SET Host = '%' WHERE User = 'root';
#刷新权限
FLUSH PRIVILEGES;
#加入时区
# source ./mysql@timezone.sql;
