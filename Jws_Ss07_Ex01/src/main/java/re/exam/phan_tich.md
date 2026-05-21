việc chèn system.currenttimemillis trực tiếp trong từng phương thức đã trộn lẫn logic nghiệp vụ với logic đo thời gian,
vi phạm nguyên tắc tách biệt mối quan tâm và nguyên lý một trách nhiệm.
điều này làm code lặp lại, khó bảo trì,
mỗi lần đổi cách đo thời gian phải sửa ở nhiều chỗ.
cần tách phần đo hiệu năng ra thành một aspect dùng aop để tự động áp dụng cho các phương thức trong gói service.