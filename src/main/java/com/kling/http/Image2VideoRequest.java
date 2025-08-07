package com.kling.http;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Image2VideoRequest {

    /**
     * 模型名称
     * 枚举值：kling-v1, kling-v1-6, kling-v2-master, kling-v2-1-master
     */
    private String modelName = "kling-v1";

    /**
     * 参考图像
     * 支持传入图片Base64编码或图片URL
     * 请注意，若您使用base64的方式，请确保您传递的所有图像数据参数均采用Base64编码格式。在提交数据时，请不要在Base64编码字符串前添加任何前缀，例如data:image/png;base64,。正确的参数格式应该直接是Base64编码后的字符串。
     * 示例：
     * 正确的Base64编码参数：
     * 1
     * iVBORw0KGgoAAAANSUhEUgAAAAUAAAAFCAYAAACNbyblAAAAHElEQVQI12P4//8/w38GIAXDIBKE0DHxgljNBAAO9TXL0Y4OHwAAAABJRU5ErkJggg==
     * 错误的Base64编码参数（包含data:前缀）：
     * 1
     * data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAFCAYAAACNbyblAAAAHElEQVQI12P4//8/w38GI
     */
    private String image;

    /**
     * 参考图像 - 尾帧控制
     * 支持传入图片Base64编码或图片URL
     * 请注意，若您使用base64的方式，请确保您传递的所有图像数据参数均采用Base64编码格式。在提交数据时，请不要在Base64编码字符串前添加任何前缀，例如data:image/png;base64,。正确的参数格式应该直接是Base64编码后的字符串。
     * 示例：
     * 正确的Base64编码参数：
     * 1
     * iVBORw0KGgoAAAANSUhEUgAAAAUAAAAFCAYAAACNbyblAAAAHElEQVQI12P4//8/w38GIAXDIBKE0DHxgljNBAAO9TXL0Y4OHwAAAABJRU5ErkJggg==
     * 错误的Base64编码参数（包含data:前缀）：
     * 1
     * data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAFCAYAAACNbyblAAAAHElEQVQI12P4//8/w38GIAXDIBKE0DHxgljNBAAO9TXL0Y4OHwAAAABJRU5ErkJggg==
     * 请仅提供Base64编码的字符串部分，以便系统能够正确处理和解析您的数据。
     * 图片格式支持.jpg / .jpeg / .png
     * 图片文件大小不能超过10MB，图片宽高尺寸不小于300px
     * image 参数与 image_tail 参数至少二选一，二者不能同时为空
     * image+image_tail参数、dynamic_masks/static_mask参数、camera_control参数三选一，不能同时使用
     */
    private String imageTail;

    /**
     * 正向文本提示词
     * 不能超过2500个字
     */
    private String prompt;

    /**
     * 负向文本提示词
     * 不能超过2500个字符
     */
    private String negativePrompt = "";

    /**
     * 生成视频的自由度；值越大，模型自由度越小，与用户输入的提示词相关性越强
     * 取值范围：[0, 1]
     */
    private Float cfgScale = 0.5f;

    /**
     * 生成视频的模式
     * 枚举值：std，pro
     */
    private String mode = "std";

    /**
     * 静态笔刷涂抹区域
     */
    private String staticMask;

    /**
     * 动态笔刷配置列表
     */
    private DynamicMask[] dynamicMasks;

    /**
     * 控制摄像机运动的协议
     */
    private CameraControl cameraControl;

    /**
     * 生成视频时长，单位s
     * 枚举值：5，10
     */
    private String duration = "5";

    /**
     * 本次任务结果回调通知地址
     */
    private String callbackUrl;

    /**
     * 自定义任务ID
     */
    private String externalTaskId;

    @Data
    @NoArgsConstructor
    public static class DynamicMask {
        /**
         * 动态笔刷涂抹区域
         */
        private String mask;

        /**
         * 运动轨迹坐标序列
         */
        private Trajectory[] trajectories;
    }

    @Data
    @NoArgsConstructor
    public static class Trajectory {
        /**
         * 轨迹点横坐标
         */
        private Integer x;

        /**
         * 轨迹点纵坐标
         */
        private Integer y;
    }

    @Data
    @NoArgsConstructor
    public static class CameraControl {
        /**
         * 预定义的运镜类型
         * 枚举值："simple", "down_back", "forward_up", "right_turn_forward", "left_turn_forward"
         */
        private String type;

        /**
         * 包含六个字段，用于指定摄像机在不同方向上的运动或变化
         */
        private Config config;

        @Data
        @NoArgsConstructor
        public static class Config {
            /**
             * 水平运镜，控制摄像机在水平方向上的移动量（沿x轴平移）
             * 取值范围：[-10, 10]
             */
            private Float horizontal;

            /**
             * 垂直运镜，控制摄像机在垂直方向上的移动量（沿y轴平移）
             * 取值范围：[-10, 10]
             */
            private Float vertical;

            /**
             * 水平摇镜，控制摄像机在水平面上的旋转量（绕y轴旋转）
             * 取值范围：[-10, 10]
             */
            private Float pan;

            /**
             * 垂直摇镜，控制摄像机在垂直面上的旋转量（沿x轴旋转）
             * 取值范围：[-10, 10]
             */
            private Float tilt;

            /**
             * 旋转运镜，控制摄像机的滚动量（绕z轴旋转）
             * 取值范围：[-10, 10]
             */
            private Float roll;

            /**
             * 变焦，控制摄像机的焦距变化，影响视野的远近
             * 取值范围：[-10, 10]
             */
            private Float zoom;
        }
    }

}