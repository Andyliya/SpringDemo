package com.andy.springdemo.entity.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "user")
public class User implements Serializable {
    @NotNull(message = "ID不能为空")
    @TableId(type = IdType.AUTO)
    private Long id;
    @NotBlank(message = "名称不能为空")
    private String name;
    @Serial
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
