-- 1. 查询员工的姓名 , 及所属的部门名称 (隐式内连接实现)
SELECT tb_emp.name,tb_dept.name
FROM tb_emp,tb_dept
WHERE tb_emp.dept_id=tb_dept.id;

-- 2. 查询员工的姓名 , 及所属的部门名称 (显式内连接实现)
SELECT e.name,d.name
FROM tb_emp e JOIN tb_dept d ON e.dept_id=d.id;

-- 3. 查询员工的 姓名、性别、职位、部门名称 （隐式内连接）
SELECT e.name,e.gender,e.job,d.name
FROM tb_emp e,tb_dept d
WHERE e.dept_id=d.id

-- 4. 查询 薪资 高于 10000 的员工的姓名、性别、职位、部门名称（显式内连接）
SELECT e.name,e.gender,e.job,d.name
FROM tb_emp e join tb_dept d ON e.dept_id=d.id
WHERE e.salary>10000;

-- 5. 查询员工表 所有 员工的姓名, 和对应的部门名称 (左外连接)
SELECT e.name,d.name
FROM tb_emp e LEFT JOIN tb_dept d ON e.dept_id=d.id;

-- 6. 查询员工表 所有 员工的姓名, 和对应的部门名称 (右外连接)
SELECT e.name,d.name
FROM tb_dept d RIGHT JOIN tb_emp e ON e.dept_id=d.id;

-- 7. 查询部门表 所有 部门的名称, 和对应的员工名称 (右外连接)
SELECT d.name,e.name
FROM tb_emp e RIGHT JOIN tb_dept d ON e.dept_id=d.id;

-- 8. 查询 "教研部" 的所有员工信息 （标量子查询）
SELECT *
FROM tb_emp
WHERE dept_id=
  (SELECT id
  FROM tb_dept
  WHERE name='教研部'
  );

-- 9. 查询在 "方东白" 入职之后的员工信息 （标量子查询）
SELECT *
FROM tb_emp
WHERE entrydate>
  (SELECT entrydate
  FROM tb_emp
  WHERE name='方东白');

-- 10. 查询 "教研部" 和 "咨询部" 的所有员工信息 （列子查询）
SELECT *
FROM tb_emp
WHERE dept_id IN
  (SELECT id
  FROM tb_dept
  WHERE name='教研部'
  OR name='咨询部');

-- 11. 查询与 "韦一笑" 的入职日期 及 职位都相同的员工信息 （行子查询）
SELECT *
FROM tb_emp
WHERE entrydate=
  (SELECT entrydate
  FROM tb_emp
  WHERE name='韦一笑')
AND job=
  (SELECT job
  FROM tb_emp
  WHERE name='韦一笑');
  

-- 12. 查询入职日期是 "2006-01-01" 之后的员工信息 , 及其部门信息 （表子查询）
SELECT e.id,e.username,e.password,e.name,e.gender,e.image,e.job,e.entrydate,e.dept_id,e.salary,e.create_time,e.update_time,
d.id,d.name,d.create_time,d.update_time
FROM tb_emp e LEFT JOIN tb_dept d ON e.dept_id=d.id
WHERE e.entrydate>'2006-01-01'; 

-- 13. 查询 拥有员工的 部门ID、部门名称 (没有员工的部门无需展示)
SELECT id,name
FROM tb_dept
WHERE EXISTS
  (SELECT 1
  FROM tb_emp
  WHERE tb_emp.dept_id
  =tb_dept.id);

-- 14. 查询所有 在 2010-01-01 之后入职的员工, 及其归属的部门名称; 如果员工没有分配部门, 也需要展示出来
SELECT e.name,d.name
FROM tb_emp e LEFT JOIN tb_dept d ON e.dept_id=d.id
WHERE e.entrydate>'2010-01-01';

-- 15. 查询 "教研部" 员工的平均工资
SELECT AVG(salary)
FROM tb_emp
WHERE dept_id=
  (SELECT id
  FROM tb_dept
  WHERE name='教研部');

-- 16. 查询工资比 "俞莲舟" 高的员工信息。
SELECT *
FROM tb_emp
WHERE salary>
  (SELECT salary
  FROM tb_emp
  WHERE name='俞莲舟');

-- 17. 查询 工资 比该企业员工的平均薪资 还要高的员工信息
SELECT *
FROM tb_emp
WHERE salary>
  (SELECT AVG(salary)
  FROM tb_emp);

-- 18. 查询所有的部门信息, 并统计部门的员工人数
SELECT d.id,d.name,d.create_time,d.update_time,count(e.id)
FROM tb_emp e RIGHT JOIN tb_dept d ON e.dept_id=d.id
GROUP BY d.id;

-- 19. 查询所有员工的 姓名, 工资 , 及 工资等级 (有难度的哦)
SELECT name,salary,grade
FROM tb_emp e JOIN tb_salgrade s ON e.salary BETWEEN s.losal AND s.hisal;

-- 20. 查询 "教研部" 所有员工的信息 及 工资等级 (有难度的哦)
SELECT e.*,grade
FROM tb_emp e JOIN tb_salgrade s ON e.salary BETWEEN s.losal AND s.hisal
WHERE dept_id=
  (SELECT id
  FROM tb_dept
  WHERE name='教研部');

-- 21. 查询 工资 低于 本部门平均工资的员工信息 (有难度的哦)
SELECT *
FROM tb_emp e1
WHERE salary<
  (SELECT AVG(salary)
  FROM tb_emp e2
  WHERE e2.dept_id=e1.dept_id);

-- 22. 列出所有部门的详细信息(包括部门ID, 部门名称)和人数 
SELECT d.id,d.name,d.create_time,d.update_time,COUNT(e.id)
FROM tb_dept d LEFT JOIN tb_emp e ON e.dept_id=d.id
GROUP BY(d.id);

-- 23、取得每个薪资等级有多少员工  (有难度的哦)
SELECT grade, COUNT(id)
FROM tb_salgrade s JOIN tb_emp e ON e.salary BETWEEN s.losal AND s.hisal
GROUP BY (grade); 

-- 24. 取得每个部门最高薪水的人员名称
SELECT dept_id,name
FROM tb_emp e1
WHERE salary=
  (SELECT max(salary)
  FROM tb_emp e2
  WHERE e2.dept_id=e1.dept_id);
