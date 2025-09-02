create table if not exists ticket
(
    id              int auto_increment comment 'ID'
        primary key,
    name            varchar(100)   not null comment '票名',
    total_stock     int            not null comment '发放总数',
    remaining_stock int            not null comment '剩余数量',
    price           decimal(10, 2) not null comment '价格'
)
    comment '存票';

create table if not exists user
(
    id   int auto_increment comment 'ID'
        primary key,
    name varchar(50) null comment '名称'
)
    comment '用户';

create table if not exists `order`
(
    id        int auto_increment comment 'ID'
        primary key,
    user_id   int not null comment '用户ID',
    ticket_id int not null comment '票ID',
    quantity  int not null comment '数量',
    constraint order_ibfk_1
        foreign key (user_id) references user (id)
            on delete cascade,
    constraint order_ibfk_2
        foreign key (ticket_id) references ticket (id)
            on delete cascade
)
    comment '订单';

create index ticket_id
    on `order` (ticket_id);

create index user_id
    on `order` (user_id);

create table if not exists `good`
(
    id        int auto_increment comment 'ID'
        primary key,
    name      varchar(100)   not null comment '商品名称',
    price     double         not null comment '价格',
    total     int            not null comment '库存',
    remain    int            not null comment '剩余库存'
)
    comment '商品';
