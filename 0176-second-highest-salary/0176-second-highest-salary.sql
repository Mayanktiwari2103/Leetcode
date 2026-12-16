# Write your MySQL query statement below
select (
    select MAX(salary) from employee where salary <(
        select MAX(salary) from employee
    )
)AS SecondHighestSalary