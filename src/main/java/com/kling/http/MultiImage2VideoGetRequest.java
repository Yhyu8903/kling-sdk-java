package com.kling.http;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MultiImage2VideoGetRequest {

    /**
     文生视频的任务ID
     请求路径参数，直接将值填写在请求路径中，与external_task_id两种查询方式二选一
     */
    private String task_id ;

    /**
     * 文生视频的自定义任务ID
     * 创建任务时填写的external_task_id，与task_id两种查询方式二选一
     */
    private String external_task_id;


}