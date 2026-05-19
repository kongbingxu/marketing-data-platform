package com.br.marketing.infrastructure.db.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 * 客服拨打记录表
 * </p>
 *
 * @author WJM
 * @since 2024-04-03
 */
@TableName("b_call_record")
@Data
public class CallRecordPO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 公司ID
     */
    private Integer cid;

    private String apiCode;

    /**
     * 回调参数类型(1:拨打结果 2:短信发送结果)
     */
    private Integer callBackType;

    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 任务编号
     */
    private Integer taskId;

    /**
     * 案件编号
     */
    private String caseNum;

    /**
     * 案件状态(0-导入中;1-等待外呼/导入成功;2-导入失败;3-上传失败;4-正在外呼;5-已完成;6-黑名单;7-案件受限;8-暂停;9-取消;10-中原银行-账户余额已足;11-自有tts准备中;12-外呼失败;13-接通限制;14-敏感;15-已转化;16-已失效;)
     */
    private Integer caseStatus;

    /**
     * 案件拨打次数
     */
    private Integer dialCount;

    /**
     * 通话记录编号
     */
    private String sessionId;

    /**
     * 开始外呼时间
     */
    private LocalDateTime callStartTime;

    /**
     * 外呼接通时间
     */
    private LocalDateTime callConnectTime;

    /**
     * 外呼结束时间
     */
    private LocalDateTime callEndTime;

    /**
     * 对话轮次
     */
    private Integer dialogTurn;

    /**
     * 通话状态(1-已接听;2-空号;3-关机;4-停机;5-无人接听;6-无法接通;7-通话中;8-呼叫失败;9-来电提醒;10-用户挂断;11-号码有误/不存在;12-黑名单;13-呼叫限制;14-无需拨打;15-接通限制;16-敏感;17-已转化;18-已失效;)
     */
    private Integer callStatus;

    /**
     * 是否接通(0-否;1-是)
     */
    private Integer isConnect;

    /**
     * 交互文本
     */
    private String callDialog;

    /**
     * 用户信息
     */
    private String userProperties;

    /**
     * 第n次拨打
     */
    private Integer dialRounds;

    /**
     * 录音地址
     */
    private String recordingPath;

    /**
     * 意向等级 A级(有明确意向）;B级(可能有意向);C级(明确拒绝);D级(用户忙);E级(拨打失败);F级(无效客户)
     */
    private String intentionGrade;

    /**
     * 标签列表
     */
    private String tagList;

    /**
     * 入库时间
     */
    private LocalDateTime createTime;

    /**
     * 线路名称
     */
    private String lineName;
}
