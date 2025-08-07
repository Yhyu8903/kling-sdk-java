可灵爱ai非官方sdk，大部分接口借助AI实现，只完成了基本测试。

初始化客户端       

        KlingClient klingClient = new KlingClient("ak", "sk");

创建文生视频任务

        Text2VideoRequest text2VideoRequest =new Text2VideoRequest();
        text2VideoRequest.setPrompt("一个boy在看电影");
        KLingResponse<Text2VideoData> kLingResponse = klingClient.text2video(text2VideoRequest);
        log.info("=={}",kLingResponse);
查询指定的任务

        Text2VideoGetRequest getRequest = new Text2VideoGetRequest();
        getRequest.setTask_id("kling-v1");
        getRequest.setExternal_task_id("00000");
        KLingResponse<Text2VideoGetData> kLingResponse = klingClient.text2videoGet(getRequest);
        log.info("=={}",kLingResponse);
查询任务列表

        KLingResponse<List<Text2VideoGetData>> kLingResponse = klingClient.text2videoGetPage(1,10);
        log.info("=={}",kLingResponse);

创建图片生视频任务

        Image2VideoRequest image2VideoRequest =new Image2VideoRequest();
        image2VideoRequest.setImage("https://h2.inkwai.com/bs2/upload-ylab-stunt/se/ai_portal_queue_mmu_image_upscale_aiweb/3214b798-e1b4-4b00-b7af-72b5b0417420_raw_image_0.jpg");
        KLingResponse<Image2VideoData> kLingResponse = klingClient.image2video(image2VideoRequest);
        log.info("=={}",kLingResponse);

查询图片生视频任务

        Image2VideoGetRequest image2VideoGetRequest =new Image2VideoGetRequest();
        image2VideoGetRequest.setTask_id("kling-v1");
        KLingResponse<Image2VideoData> text2VideoGetDataKLingResponse = klingClient.image2videoGet(image2VideoGetRequest);
        log.info("=={}",text2VideoGetDataKLingResponse);

查询图片生视频任务列表

        KLingResponse<List<Text2VideoGetData>> kLingResponse = klingClient.image2videoGetPage(1, 11);
        log.info("=={}",kLingResponse);

创建多图片生视频任务

        MultiImage2VideoRequest request = new MultiImage2VideoRequest();
        List<MultiImage2VideoRequest.ImageList> imageList = new ArrayList<>();
        MultiImage2VideoRequest.ImageList imageList1=new MultiImage2VideoRequest.ImageList();
        imageList1.setImage("https://kling-public.oss-cn-hangzhou.aliyuncs.com/kling-public/demo/image/image1.png");
        imageList.add(imageList1);
        request.setImage_list(imageList);
        request.setPrompt("A man is playing a game");
        KLingResponse<MultiImage2VideoData> kLingResponse = klingClient.multiImage2video(request);
        log.info("kLingResponse:{}", kLingResponse);

还有视频延长、对口型、视频特效等未实现 懒得写了 ，基本每种功能就3个接口，api 比较规整 也简单。有需要的自己继续开发吧