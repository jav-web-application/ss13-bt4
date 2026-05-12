package com.hackathon.bt4;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines(LocalDate today) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";
            Query<Medicine> query = session.createQuery(hql, Medicine.class);
            query.setParameter("currentDate", today);
            return query.getResultList();
        }
    }

//    So sánh HQL và Native Query:
//
//Native Query (SQL thuần): viết trực tiếp câu lệnh SQL dựa trên tên bảng và tên cột trong DB. Nếu đổi tên bảng/cột, toàn bộ code Java sẽ bị lỗi vì không còn khớp với DB.
//
//HQL (Hibernate Query Language): viết truy vấn dựa trên Entity class và thuộc tính trong Java, không phụ thuộc vào tên bảng/cột thực tế. Hibernate sẽ tự ánh xạ sang SQL phù hợp.
//
//Tại sao HQL an toàn hơn khi cấu hình DB thay đổi?
//Vì HQL dựa trên entity và mapping, nên nếu đổi tên bảng/cột trong DB, chỉ cần chỉnh lại annotation trong entity (@Table, @Column). Toàn bộ HQL vẫn chạy bình thường, không cần sửa từng câu SQL. Điều này giúp mã nguồn ít phụ thuộc vào DB và dễ bảo trì.
}

