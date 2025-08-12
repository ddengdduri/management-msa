package com.ksy.management.hr_service.domain.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;

import com.ksy.management.hr_service.domain.dto.SearchEmployeeDto;
import com.ksy.management.hr_service.domain.entity.Employee;
import static com.ksy.management.hr_service.domain.entity.QDepartment.department;
import static com.ksy.management.hr_service.domain.entity.QEmployee.employee;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class EmployeeRepositoryImpl implements EmployeeCustomRepository {
  
        private final JPAQueryFactory jpaQueryFactory;

        @Override
        public Page<Employee> findAllBySearch(SearchEmployeeDto dto, boolean resigned) {
            int pageNumber = dto.getPageIndex() - 1;
            int pageSize = dto.getPageSize();
            Pageable pageable = PageRequest.of(pageNumber, pageSize,
                    Sort.by(Sort.Direction.fromString(dto.getOrderDir()), dto.getOrderName()));
    
            BooleanBuilder builder = new BooleanBuilder();
            builder.and(employee.resigned.eq(resigned));
    
            if (dto.getDepartmentName() != null) {
                builder.and(employee.department.name.eq(dto.getDepartmentName()));
            }
            if (dto.getPosition() != null) {
                builder.and(employee.position.eq(dto.getPosition()));
            }
            if (dto.getUserName() != null) {
                builder.and(employee.employeeCode.containsIgnoreCase(dto.getUserName()));
            }
            if (dto.getSearchText() != null) {
                builder.and(employee.employeeCode.containsIgnoreCase(dto.getSearchText()));
            }
    
            List<Employee> result = jpaQueryFactory.selectFrom(employee)
                .join(employee.department, department).fetchJoin()
                .where(builder)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(getOrderSpecifier(pageable))
                .fetch();
    
            JPAQuery<Long> countQuery = jpaQueryFactory.select(employee.count())
                .from(employee)
                .where(builder);
    
            return PageableExecutionUtils.getPage(result, pageable, countQuery::fetchOne);
        }
    
        private OrderSpecifier<?> getOrderSpecifier(Pageable pageable) {
                if (!pageable.getSort().isEmpty()) {
                        for (Sort.Order order : pageable.getSort()) {
                                Order direction = order.getDirection().isAscending() ? Order.ASC : Order.DESC;
                                switch (order.getProperty()) {
                                        case "employeeCode":
                                        return new OrderSpecifier<>(direction, employee.employeeCode);
                                        case "userName":
                                        return new OrderSpecifier<>(direction, employee.employeeCode);
                                        case "position":
                                        return new OrderSpecifier<>(direction, employee.position);
                                        case "departmentName":
                                        return new OrderSpecifier<>(direction, employee.department.name);
                                        default:
                                        return new OrderSpecifier<>(direction, employee.id);
                                }
                        }
                }
                return null;
        }
}            
