package ru.yoomoney.sdk.kassa.payments.api.model.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bK\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u0003¢\u0006\u0002\u0010\u001bJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003Jù\u0001\u0010M\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\b\b\u0003\u0010\u000e\u001a\u00020\u00032\b\b\u0003\u0010\u000f\u001a\u00020\u00032\b\b\u0003\u0010\u0010\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u00032\b\b\u0003\u0010\u0012\u001a\u00020\u00032\b\b\u0003\u0010\u0013\u001a\u00020\u00032\b\b\u0003\u0010\u0014\u001a\u00020\u00032\b\b\u0003\u0010\u0015\u001a\u00020\u00032\b\b\u0003\u0010\u0016\u001a\u00020\u00032\b\b\u0003\u0010\u0017\u001a\u00020\u00032\b\b\u0003\u0010\u0018\u001a\u00020\u00032\b\b\u0003\u0010\u0019\u001a\u00020\u00032\b\b\u0003\u0010\u001a\u001a\u00020\u0003HÆ\u0001J\u0013\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020RHÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001d¨\u0006T"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/config/SavePaymentMethodOptionTextsResponse;", "", "switchRecurrentOnBindOnTitle", "", "switchRecurrentOnBindOnSubtitle", "switchRecurrentOnBindOffTitle", "switchRecurrentOnBindOffSubtitle", "switchRecurrentOffBindOnTitle", "switchRecurrentOffBindOnSubtitle", "messageRecurrentOnBindOnTitle", "messageRecurrentOnBindOnSubtitle", "messageRecurrentOnBindOffTitle", "messageRecurrentOnBindOffSubtitle", "messageRecurrentOffBindOnTitle", "messageRecurrentOffBindOnSubtitle", "screenRecurrentOnBindOnTitle", "screenRecurrentOnBindOnText", "screenRecurrentOnBindOffTitle", "screenRecurrentOnBindOffText", "screenRecurrentOffBindOnTitle", "screenRecurrentOffBindOnText", "screenRecurrentOnSberpayTitle", "screenRecurrentOnSberpayText", "messageRecurrentOnSBPTitle", "switchRecurrentOnSBPTitle", "messageRecurrentOnSberPayTitle", "switchRecurrentOnSberPayTitle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageRecurrentOffBindOnSubtitle", "()Ljava/lang/String;", "getMessageRecurrentOffBindOnTitle", "getMessageRecurrentOnBindOffSubtitle", "getMessageRecurrentOnBindOffTitle", "getMessageRecurrentOnBindOnSubtitle", "getMessageRecurrentOnBindOnTitle", "getMessageRecurrentOnSBPTitle", "getMessageRecurrentOnSberPayTitle", "getScreenRecurrentOffBindOnText", "getScreenRecurrentOffBindOnTitle", "getScreenRecurrentOnBindOffText", "getScreenRecurrentOnBindOffTitle", "getScreenRecurrentOnBindOnText", "getScreenRecurrentOnBindOnTitle", "getScreenRecurrentOnSberpayText", "getScreenRecurrentOnSberpayTitle", "getSwitchRecurrentOffBindOnSubtitle", "getSwitchRecurrentOffBindOnTitle", "getSwitchRecurrentOnBindOffSubtitle", "getSwitchRecurrentOnBindOffTitle", "getSwitchRecurrentOnBindOnSubtitle", "getSwitchRecurrentOnBindOnTitle", "getSwitchRecurrentOnSBPTitle", "getSwitchRecurrentOnSberPayTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class SavePaymentMethodOptionTextsResponse {

    @NotNull
    private final String messageRecurrentOffBindOnSubtitle;

    @NotNull
    private final String messageRecurrentOffBindOnTitle;

    @NotNull
    private final String messageRecurrentOnBindOffSubtitle;

    @NotNull
    private final String messageRecurrentOnBindOffTitle;

    @NotNull
    private final String messageRecurrentOnBindOnSubtitle;

    @NotNull
    private final String messageRecurrentOnBindOnTitle;

    @NotNull
    private final String messageRecurrentOnSBPTitle;

    @NotNull
    private final String messageRecurrentOnSberPayTitle;

    @NotNull
    private final String screenRecurrentOffBindOnText;

    @NotNull
    private final String screenRecurrentOffBindOnTitle;

    @NotNull
    private final String screenRecurrentOnBindOffText;

    @NotNull
    private final String screenRecurrentOnBindOffTitle;

    @NotNull
    private final String screenRecurrentOnBindOnText;

    @NotNull
    private final String screenRecurrentOnBindOnTitle;

    @NotNull
    private final String screenRecurrentOnSberpayText;

    @NotNull
    private final String screenRecurrentOnSberpayTitle;

    @NotNull
    private final String switchRecurrentOffBindOnSubtitle;

    @NotNull
    private final String switchRecurrentOffBindOnTitle;

    @NotNull
    private final String switchRecurrentOnBindOffSubtitle;

    @NotNull
    private final String switchRecurrentOnBindOffTitle;

    @NotNull
    private final String switchRecurrentOnBindOnSubtitle;

    @NotNull
    private final String switchRecurrentOnBindOnTitle;

    @NotNull
    private final String switchRecurrentOnSBPTitle;

    @NotNull
    private final String switchRecurrentOnSberPayTitle;

    public SavePaymentMethodOptionTextsResponse(@JsonProperty("switchRecurrentOnBindOnTitle") @NotNull String switchRecurrentOnBindOnTitle, @JsonProperty("switchRecurrentOnBindOnSubtitle") @NotNull String switchRecurrentOnBindOnSubtitle, @JsonProperty("switchRecurrentOnBindOffTitle") @NotNull String switchRecurrentOnBindOffTitle, @JsonProperty("switchRecurrentOnBindOffSubtitle") @NotNull String switchRecurrentOnBindOffSubtitle, @JsonProperty("switchRecurrentOffBindOnTitle") @NotNull String switchRecurrentOffBindOnTitle, @JsonProperty("switchRecurrentOffBindOnSubtitle") @NotNull String switchRecurrentOffBindOnSubtitle, @JsonProperty("messageRecurrentOnBindOnTitle") @NotNull String messageRecurrentOnBindOnTitle, @JsonProperty("messageRecurrentOnBindOnSubtitle") @NotNull String messageRecurrentOnBindOnSubtitle, @JsonProperty("messageRecurrentOnBindOffTitle") @NotNull String messageRecurrentOnBindOffTitle, @JsonProperty("messageRecurrentOnBindOffSubtitle") @NotNull String messageRecurrentOnBindOffSubtitle, @JsonProperty("messageRecurrentOffBindOnTitle") @NotNull String messageRecurrentOffBindOnTitle, @JsonProperty("messageRecurrentOffBindOnSubtitle") @NotNull String messageRecurrentOffBindOnSubtitle, @JsonProperty("screenRecurrentOnBindOnTitle") @NotNull String screenRecurrentOnBindOnTitle, @JsonProperty("screenRecurrentOnBindOnText") @NotNull String screenRecurrentOnBindOnText, @JsonProperty("screenRecurrentOnBindOffTitle") @NotNull String screenRecurrentOnBindOffTitle, @JsonProperty("screenRecurrentOnBindOffText") @NotNull String screenRecurrentOnBindOffText, @JsonProperty("screenRecurrentOffBindOnTitle") @NotNull String screenRecurrentOffBindOnTitle, @JsonProperty("screenRecurrentOffBindOnText") @NotNull String screenRecurrentOffBindOnText, @JsonProperty("screenRecurrentOnSberpayTitle") @NotNull String screenRecurrentOnSberpayTitle, @JsonProperty("screenRecurrentOnSberpayText") @NotNull String screenRecurrentOnSberpayText, @JsonProperty("messageRecurrentOnSBPTitle") @NotNull String messageRecurrentOnSBPTitle, @JsonProperty("switchRecurrentOnSBPTitle") @NotNull String switchRecurrentOnSBPTitle, @JsonProperty("messageRecurrentOnSberPayTitle") @NotNull String messageRecurrentOnSberPayTitle, @JsonProperty("switchRecurrentOnSberPayTitle") @NotNull String switchRecurrentOnSberPayTitle) {
        Intrinsics.m151744j(switchRecurrentOnBindOnTitle, "switchRecurrentOnBindOnTitle");
        Intrinsics.m151744j(switchRecurrentOnBindOnSubtitle, "switchRecurrentOnBindOnSubtitle");
        Intrinsics.m151744j(switchRecurrentOnBindOffTitle, "switchRecurrentOnBindOffTitle");
        Intrinsics.m151744j(switchRecurrentOnBindOffSubtitle, "switchRecurrentOnBindOffSubtitle");
        Intrinsics.m151744j(switchRecurrentOffBindOnTitle, "switchRecurrentOffBindOnTitle");
        Intrinsics.m151744j(switchRecurrentOffBindOnSubtitle, "switchRecurrentOffBindOnSubtitle");
        Intrinsics.m151744j(messageRecurrentOnBindOnTitle, "messageRecurrentOnBindOnTitle");
        Intrinsics.m151744j(messageRecurrentOnBindOnSubtitle, "messageRecurrentOnBindOnSubtitle");
        Intrinsics.m151744j(messageRecurrentOnBindOffTitle, "messageRecurrentOnBindOffTitle");
        Intrinsics.m151744j(messageRecurrentOnBindOffSubtitle, "messageRecurrentOnBindOffSubtitle");
        Intrinsics.m151744j(messageRecurrentOffBindOnTitle, "messageRecurrentOffBindOnTitle");
        Intrinsics.m151744j(messageRecurrentOffBindOnSubtitle, "messageRecurrentOffBindOnSubtitle");
        Intrinsics.m151744j(screenRecurrentOnBindOnTitle, "screenRecurrentOnBindOnTitle");
        Intrinsics.m151744j(screenRecurrentOnBindOnText, "screenRecurrentOnBindOnText");
        Intrinsics.m151744j(screenRecurrentOnBindOffTitle, "screenRecurrentOnBindOffTitle");
        Intrinsics.m151744j(screenRecurrentOnBindOffText, "screenRecurrentOnBindOffText");
        Intrinsics.m151744j(screenRecurrentOffBindOnTitle, "screenRecurrentOffBindOnTitle");
        Intrinsics.m151744j(screenRecurrentOffBindOnText, "screenRecurrentOffBindOnText");
        Intrinsics.m151744j(screenRecurrentOnSberpayTitle, "screenRecurrentOnSberpayTitle");
        Intrinsics.m151744j(screenRecurrentOnSberpayText, "screenRecurrentOnSberpayText");
        Intrinsics.m151744j(messageRecurrentOnSBPTitle, "messageRecurrentOnSBPTitle");
        Intrinsics.m151744j(switchRecurrentOnSBPTitle, "switchRecurrentOnSBPTitle");
        Intrinsics.m151744j(messageRecurrentOnSberPayTitle, "messageRecurrentOnSberPayTitle");
        Intrinsics.m151744j(switchRecurrentOnSberPayTitle, "switchRecurrentOnSberPayTitle");
        this.switchRecurrentOnBindOnTitle = switchRecurrentOnBindOnTitle;
        this.switchRecurrentOnBindOnSubtitle = switchRecurrentOnBindOnSubtitle;
        this.switchRecurrentOnBindOffTitle = switchRecurrentOnBindOffTitle;
        this.switchRecurrentOnBindOffSubtitle = switchRecurrentOnBindOffSubtitle;
        this.switchRecurrentOffBindOnTitle = switchRecurrentOffBindOnTitle;
        this.switchRecurrentOffBindOnSubtitle = switchRecurrentOffBindOnSubtitle;
        this.messageRecurrentOnBindOnTitle = messageRecurrentOnBindOnTitle;
        this.messageRecurrentOnBindOnSubtitle = messageRecurrentOnBindOnSubtitle;
        this.messageRecurrentOnBindOffTitle = messageRecurrentOnBindOffTitle;
        this.messageRecurrentOnBindOffSubtitle = messageRecurrentOnBindOffSubtitle;
        this.messageRecurrentOffBindOnTitle = messageRecurrentOffBindOnTitle;
        this.messageRecurrentOffBindOnSubtitle = messageRecurrentOffBindOnSubtitle;
        this.screenRecurrentOnBindOnTitle = screenRecurrentOnBindOnTitle;
        this.screenRecurrentOnBindOnText = screenRecurrentOnBindOnText;
        this.screenRecurrentOnBindOffTitle = screenRecurrentOnBindOffTitle;
        this.screenRecurrentOnBindOffText = screenRecurrentOnBindOffText;
        this.screenRecurrentOffBindOnTitle = screenRecurrentOffBindOnTitle;
        this.screenRecurrentOffBindOnText = screenRecurrentOffBindOnText;
        this.screenRecurrentOnSberpayTitle = screenRecurrentOnSberpayTitle;
        this.screenRecurrentOnSberpayText = screenRecurrentOnSberpayText;
        this.messageRecurrentOnSBPTitle = messageRecurrentOnSBPTitle;
        this.switchRecurrentOnSBPTitle = switchRecurrentOnSBPTitle;
        this.messageRecurrentOnSberPayTitle = messageRecurrentOnSberPayTitle;
        this.switchRecurrentOnSberPayTitle = switchRecurrentOnSberPayTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwitchRecurrentOnBindOnTitle() {
        return this.switchRecurrentOnBindOnTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMessageRecurrentOnBindOffSubtitle() {
        return this.messageRecurrentOnBindOffSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMessageRecurrentOffBindOnTitle() {
        return this.messageRecurrentOffBindOnTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMessageRecurrentOffBindOnSubtitle() {
        return this.messageRecurrentOffBindOnSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getScreenRecurrentOnBindOnTitle() {
        return this.screenRecurrentOnBindOnTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getScreenRecurrentOnBindOnText() {
        return this.screenRecurrentOnBindOnText;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getScreenRecurrentOnBindOffTitle() {
        return this.screenRecurrentOnBindOffTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getScreenRecurrentOnBindOffText() {
        return this.screenRecurrentOnBindOffText;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getScreenRecurrentOffBindOnTitle() {
        return this.screenRecurrentOffBindOnTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getScreenRecurrentOffBindOnText() {
        return this.screenRecurrentOffBindOnText;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getScreenRecurrentOnSberpayTitle() {
        return this.screenRecurrentOnSberpayTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSwitchRecurrentOnBindOnSubtitle() {
        return this.switchRecurrentOnBindOnSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getScreenRecurrentOnSberpayText() {
        return this.screenRecurrentOnSberpayText;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getMessageRecurrentOnSBPTitle() {
        return this.messageRecurrentOnSBPTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSwitchRecurrentOnSBPTitle() {
        return this.switchRecurrentOnSBPTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getMessageRecurrentOnSberPayTitle() {
        return this.messageRecurrentOnSberPayTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSwitchRecurrentOnSberPayTitle() {
        return this.switchRecurrentOnSberPayTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSwitchRecurrentOnBindOffTitle() {
        return this.switchRecurrentOnBindOffTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSwitchRecurrentOnBindOffSubtitle() {
        return this.switchRecurrentOnBindOffSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSwitchRecurrentOffBindOnTitle() {
        return this.switchRecurrentOffBindOnTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSwitchRecurrentOffBindOnSubtitle() {
        return this.switchRecurrentOffBindOnSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMessageRecurrentOnBindOnTitle() {
        return this.messageRecurrentOnBindOnTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMessageRecurrentOnBindOnSubtitle() {
        return this.messageRecurrentOnBindOnSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMessageRecurrentOnBindOffTitle() {
        return this.messageRecurrentOnBindOffTitle;
    }

    @NotNull
    public final SavePaymentMethodOptionTextsResponse copy(@JsonProperty("switchRecurrentOnBindOnTitle") @NotNull String switchRecurrentOnBindOnTitle, @JsonProperty("switchRecurrentOnBindOnSubtitle") @NotNull String switchRecurrentOnBindOnSubtitle, @JsonProperty("switchRecurrentOnBindOffTitle") @NotNull String switchRecurrentOnBindOffTitle, @JsonProperty("switchRecurrentOnBindOffSubtitle") @NotNull String switchRecurrentOnBindOffSubtitle, @JsonProperty("switchRecurrentOffBindOnTitle") @NotNull String switchRecurrentOffBindOnTitle, @JsonProperty("switchRecurrentOffBindOnSubtitle") @NotNull String switchRecurrentOffBindOnSubtitle, @JsonProperty("messageRecurrentOnBindOnTitle") @NotNull String messageRecurrentOnBindOnTitle, @JsonProperty("messageRecurrentOnBindOnSubtitle") @NotNull String messageRecurrentOnBindOnSubtitle, @JsonProperty("messageRecurrentOnBindOffTitle") @NotNull String messageRecurrentOnBindOffTitle, @JsonProperty("messageRecurrentOnBindOffSubtitle") @NotNull String messageRecurrentOnBindOffSubtitle, @JsonProperty("messageRecurrentOffBindOnTitle") @NotNull String messageRecurrentOffBindOnTitle, @JsonProperty("messageRecurrentOffBindOnSubtitle") @NotNull String messageRecurrentOffBindOnSubtitle, @JsonProperty("screenRecurrentOnBindOnTitle") @NotNull String screenRecurrentOnBindOnTitle, @JsonProperty("screenRecurrentOnBindOnText") @NotNull String screenRecurrentOnBindOnText, @JsonProperty("screenRecurrentOnBindOffTitle") @NotNull String screenRecurrentOnBindOffTitle, @JsonProperty("screenRecurrentOnBindOffText") @NotNull String screenRecurrentOnBindOffText, @JsonProperty("screenRecurrentOffBindOnTitle") @NotNull String screenRecurrentOffBindOnTitle, @JsonProperty("screenRecurrentOffBindOnText") @NotNull String screenRecurrentOffBindOnText, @JsonProperty("screenRecurrentOnSberpayTitle") @NotNull String screenRecurrentOnSberpayTitle, @JsonProperty("screenRecurrentOnSberpayText") @NotNull String screenRecurrentOnSberpayText, @JsonProperty("messageRecurrentOnSBPTitle") @NotNull String messageRecurrentOnSBPTitle, @JsonProperty("switchRecurrentOnSBPTitle") @NotNull String switchRecurrentOnSBPTitle, @JsonProperty("messageRecurrentOnSberPayTitle") @NotNull String messageRecurrentOnSberPayTitle, @JsonProperty("switchRecurrentOnSberPayTitle") @NotNull String switchRecurrentOnSberPayTitle) {
        Intrinsics.m151744j(switchRecurrentOnBindOnTitle, "switchRecurrentOnBindOnTitle");
        Intrinsics.m151744j(switchRecurrentOnBindOnSubtitle, "switchRecurrentOnBindOnSubtitle");
        Intrinsics.m151744j(switchRecurrentOnBindOffTitle, "switchRecurrentOnBindOffTitle");
        Intrinsics.m151744j(switchRecurrentOnBindOffSubtitle, "switchRecurrentOnBindOffSubtitle");
        Intrinsics.m151744j(switchRecurrentOffBindOnTitle, "switchRecurrentOffBindOnTitle");
        Intrinsics.m151744j(switchRecurrentOffBindOnSubtitle, "switchRecurrentOffBindOnSubtitle");
        Intrinsics.m151744j(messageRecurrentOnBindOnTitle, "messageRecurrentOnBindOnTitle");
        Intrinsics.m151744j(messageRecurrentOnBindOnSubtitle, "messageRecurrentOnBindOnSubtitle");
        Intrinsics.m151744j(messageRecurrentOnBindOffTitle, "messageRecurrentOnBindOffTitle");
        Intrinsics.m151744j(messageRecurrentOnBindOffSubtitle, "messageRecurrentOnBindOffSubtitle");
        Intrinsics.m151744j(messageRecurrentOffBindOnTitle, "messageRecurrentOffBindOnTitle");
        Intrinsics.m151744j(messageRecurrentOffBindOnSubtitle, "messageRecurrentOffBindOnSubtitle");
        Intrinsics.m151744j(screenRecurrentOnBindOnTitle, "screenRecurrentOnBindOnTitle");
        Intrinsics.m151744j(screenRecurrentOnBindOnText, "screenRecurrentOnBindOnText");
        Intrinsics.m151744j(screenRecurrentOnBindOffTitle, "screenRecurrentOnBindOffTitle");
        Intrinsics.m151744j(screenRecurrentOnBindOffText, "screenRecurrentOnBindOffText");
        Intrinsics.m151744j(screenRecurrentOffBindOnTitle, "screenRecurrentOffBindOnTitle");
        Intrinsics.m151744j(screenRecurrentOffBindOnText, "screenRecurrentOffBindOnText");
        Intrinsics.m151744j(screenRecurrentOnSberpayTitle, "screenRecurrentOnSberpayTitle");
        Intrinsics.m151744j(screenRecurrentOnSberpayText, "screenRecurrentOnSberpayText");
        Intrinsics.m151744j(messageRecurrentOnSBPTitle, "messageRecurrentOnSBPTitle");
        Intrinsics.m151744j(switchRecurrentOnSBPTitle, "switchRecurrentOnSBPTitle");
        Intrinsics.m151744j(messageRecurrentOnSberPayTitle, "messageRecurrentOnSberPayTitle");
        Intrinsics.m151744j(switchRecurrentOnSberPayTitle, "switchRecurrentOnSberPayTitle");
        return new SavePaymentMethodOptionTextsResponse(switchRecurrentOnBindOnTitle, switchRecurrentOnBindOnSubtitle, switchRecurrentOnBindOffTitle, switchRecurrentOnBindOffSubtitle, switchRecurrentOffBindOnTitle, switchRecurrentOffBindOnSubtitle, messageRecurrentOnBindOnTitle, messageRecurrentOnBindOnSubtitle, messageRecurrentOnBindOffTitle, messageRecurrentOnBindOffSubtitle, messageRecurrentOffBindOnTitle, messageRecurrentOffBindOnSubtitle, screenRecurrentOnBindOnTitle, screenRecurrentOnBindOnText, screenRecurrentOnBindOffTitle, screenRecurrentOnBindOffText, screenRecurrentOffBindOnTitle, screenRecurrentOffBindOnText, screenRecurrentOnSberpayTitle, screenRecurrentOnSberpayText, messageRecurrentOnSBPTitle, switchRecurrentOnSBPTitle, messageRecurrentOnSberPayTitle, switchRecurrentOnSberPayTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavePaymentMethodOptionTextsResponse)) {
            return false;
        }
        SavePaymentMethodOptionTextsResponse savePaymentMethodOptionTextsResponse = (SavePaymentMethodOptionTextsResponse) other;
        return Intrinsics.m151739e(this.switchRecurrentOnBindOnTitle, savePaymentMethodOptionTextsResponse.switchRecurrentOnBindOnTitle) && Intrinsics.m151739e(this.switchRecurrentOnBindOnSubtitle, savePaymentMethodOptionTextsResponse.switchRecurrentOnBindOnSubtitle) && Intrinsics.m151739e(this.switchRecurrentOnBindOffTitle, savePaymentMethodOptionTextsResponse.switchRecurrentOnBindOffTitle) && Intrinsics.m151739e(this.switchRecurrentOnBindOffSubtitle, savePaymentMethodOptionTextsResponse.switchRecurrentOnBindOffSubtitle) && Intrinsics.m151739e(this.switchRecurrentOffBindOnTitle, savePaymentMethodOptionTextsResponse.switchRecurrentOffBindOnTitle) && Intrinsics.m151739e(this.switchRecurrentOffBindOnSubtitle, savePaymentMethodOptionTextsResponse.switchRecurrentOffBindOnSubtitle) && Intrinsics.m151739e(this.messageRecurrentOnBindOnTitle, savePaymentMethodOptionTextsResponse.messageRecurrentOnBindOnTitle) && Intrinsics.m151739e(this.messageRecurrentOnBindOnSubtitle, savePaymentMethodOptionTextsResponse.messageRecurrentOnBindOnSubtitle) && Intrinsics.m151739e(this.messageRecurrentOnBindOffTitle, savePaymentMethodOptionTextsResponse.messageRecurrentOnBindOffTitle) && Intrinsics.m151739e(this.messageRecurrentOnBindOffSubtitle, savePaymentMethodOptionTextsResponse.messageRecurrentOnBindOffSubtitle) && Intrinsics.m151739e(this.messageRecurrentOffBindOnTitle, savePaymentMethodOptionTextsResponse.messageRecurrentOffBindOnTitle) && Intrinsics.m151739e(this.messageRecurrentOffBindOnSubtitle, savePaymentMethodOptionTextsResponse.messageRecurrentOffBindOnSubtitle) && Intrinsics.m151739e(this.screenRecurrentOnBindOnTitle, savePaymentMethodOptionTextsResponse.screenRecurrentOnBindOnTitle) && Intrinsics.m151739e(this.screenRecurrentOnBindOnText, savePaymentMethodOptionTextsResponse.screenRecurrentOnBindOnText) && Intrinsics.m151739e(this.screenRecurrentOnBindOffTitle, savePaymentMethodOptionTextsResponse.screenRecurrentOnBindOffTitle) && Intrinsics.m151739e(this.screenRecurrentOnBindOffText, savePaymentMethodOptionTextsResponse.screenRecurrentOnBindOffText) && Intrinsics.m151739e(this.screenRecurrentOffBindOnTitle, savePaymentMethodOptionTextsResponse.screenRecurrentOffBindOnTitle) && Intrinsics.m151739e(this.screenRecurrentOffBindOnText, savePaymentMethodOptionTextsResponse.screenRecurrentOffBindOnText) && Intrinsics.m151739e(this.screenRecurrentOnSberpayTitle, savePaymentMethodOptionTextsResponse.screenRecurrentOnSberpayTitle) && Intrinsics.m151739e(this.screenRecurrentOnSberpayText, savePaymentMethodOptionTextsResponse.screenRecurrentOnSberpayText) && Intrinsics.m151739e(this.messageRecurrentOnSBPTitle, savePaymentMethodOptionTextsResponse.messageRecurrentOnSBPTitle) && Intrinsics.m151739e(this.switchRecurrentOnSBPTitle, savePaymentMethodOptionTextsResponse.switchRecurrentOnSBPTitle) && Intrinsics.m151739e(this.messageRecurrentOnSberPayTitle, savePaymentMethodOptionTextsResponse.messageRecurrentOnSberPayTitle) && Intrinsics.m151739e(this.switchRecurrentOnSberPayTitle, savePaymentMethodOptionTextsResponse.switchRecurrentOnSberPayTitle);
    }

    @NotNull
    public final String getMessageRecurrentOffBindOnSubtitle() {
        return this.messageRecurrentOffBindOnSubtitle;
    }

    @NotNull
    public final String getMessageRecurrentOffBindOnTitle() {
        return this.messageRecurrentOffBindOnTitle;
    }

    @NotNull
    public final String getMessageRecurrentOnBindOffSubtitle() {
        return this.messageRecurrentOnBindOffSubtitle;
    }

    @NotNull
    public final String getMessageRecurrentOnBindOffTitle() {
        return this.messageRecurrentOnBindOffTitle;
    }

    @NotNull
    public final String getMessageRecurrentOnBindOnSubtitle() {
        return this.messageRecurrentOnBindOnSubtitle;
    }

    @NotNull
    public final String getMessageRecurrentOnBindOnTitle() {
        return this.messageRecurrentOnBindOnTitle;
    }

    @NotNull
    public final String getMessageRecurrentOnSBPTitle() {
        return this.messageRecurrentOnSBPTitle;
    }

    @NotNull
    public final String getMessageRecurrentOnSberPayTitle() {
        return this.messageRecurrentOnSberPayTitle;
    }

    @NotNull
    public final String getScreenRecurrentOffBindOnText() {
        return this.screenRecurrentOffBindOnText;
    }

    @NotNull
    public final String getScreenRecurrentOffBindOnTitle() {
        return this.screenRecurrentOffBindOnTitle;
    }

    @NotNull
    public final String getScreenRecurrentOnBindOffText() {
        return this.screenRecurrentOnBindOffText;
    }

    @NotNull
    public final String getScreenRecurrentOnBindOffTitle() {
        return this.screenRecurrentOnBindOffTitle;
    }

    @NotNull
    public final String getScreenRecurrentOnBindOnText() {
        return this.screenRecurrentOnBindOnText;
    }

    @NotNull
    public final String getScreenRecurrentOnBindOnTitle() {
        return this.screenRecurrentOnBindOnTitle;
    }

    @NotNull
    public final String getScreenRecurrentOnSberpayText() {
        return this.screenRecurrentOnSberpayText;
    }

    @NotNull
    public final String getScreenRecurrentOnSberpayTitle() {
        return this.screenRecurrentOnSberpayTitle;
    }

    @NotNull
    public final String getSwitchRecurrentOffBindOnSubtitle() {
        return this.switchRecurrentOffBindOnSubtitle;
    }

    @NotNull
    public final String getSwitchRecurrentOffBindOnTitle() {
        return this.switchRecurrentOffBindOnTitle;
    }

    @NotNull
    public final String getSwitchRecurrentOnBindOffSubtitle() {
        return this.switchRecurrentOnBindOffSubtitle;
    }

    @NotNull
    public final String getSwitchRecurrentOnBindOffTitle() {
        return this.switchRecurrentOnBindOffTitle;
    }

    @NotNull
    public final String getSwitchRecurrentOnBindOnSubtitle() {
        return this.switchRecurrentOnBindOnSubtitle;
    }

    @NotNull
    public final String getSwitchRecurrentOnBindOnTitle() {
        return this.switchRecurrentOnBindOnTitle;
    }

    @NotNull
    public final String getSwitchRecurrentOnSBPTitle() {
        return this.switchRecurrentOnSBPTitle;
    }

    @NotNull
    public final String getSwitchRecurrentOnSberPayTitle() {
        return this.switchRecurrentOnSberPayTitle;
    }

    public int hashCode() {
        return this.switchRecurrentOnSberPayTitle.hashCode() + C0229w3.m149a(this.messageRecurrentOnSberPayTitle, C0229w3.m149a(this.switchRecurrentOnSBPTitle, C0229w3.m149a(this.messageRecurrentOnSBPTitle, C0229w3.m149a(this.screenRecurrentOnSberpayText, C0229w3.m149a(this.screenRecurrentOnSberpayTitle, C0229w3.m149a(this.screenRecurrentOffBindOnText, C0229w3.m149a(this.screenRecurrentOffBindOnTitle, C0229w3.m149a(this.screenRecurrentOnBindOffText, C0229w3.m149a(this.screenRecurrentOnBindOffTitle, C0229w3.m149a(this.screenRecurrentOnBindOnText, C0229w3.m149a(this.screenRecurrentOnBindOnTitle, C0229w3.m149a(this.messageRecurrentOffBindOnSubtitle, C0229w3.m149a(this.messageRecurrentOffBindOnTitle, C0229w3.m149a(this.messageRecurrentOnBindOffSubtitle, C0229w3.m149a(this.messageRecurrentOnBindOffTitle, C0229w3.m149a(this.messageRecurrentOnBindOnSubtitle, C0229w3.m149a(this.messageRecurrentOnBindOnTitle, C0229w3.m149a(this.switchRecurrentOffBindOnSubtitle, C0229w3.m149a(this.switchRecurrentOffBindOnTitle, C0229w3.m149a(this.switchRecurrentOnBindOffSubtitle, C0229w3.m149a(this.switchRecurrentOnBindOffTitle, C0229w3.m149a(this.switchRecurrentOnBindOnSubtitle, this.switchRecurrentOnBindOnTitle.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @NotNull
    public String toString() {
        return "SavePaymentMethodOptionTextsResponse(switchRecurrentOnBindOnTitle=" + this.switchRecurrentOnBindOnTitle + ", switchRecurrentOnBindOnSubtitle=" + this.switchRecurrentOnBindOnSubtitle + ", switchRecurrentOnBindOffTitle=" + this.switchRecurrentOnBindOffTitle + ", switchRecurrentOnBindOffSubtitle=" + this.switchRecurrentOnBindOffSubtitle + ", switchRecurrentOffBindOnTitle=" + this.switchRecurrentOffBindOnTitle + ", switchRecurrentOffBindOnSubtitle=" + this.switchRecurrentOffBindOnSubtitle + ", messageRecurrentOnBindOnTitle=" + this.messageRecurrentOnBindOnTitle + ", messageRecurrentOnBindOnSubtitle=" + this.messageRecurrentOnBindOnSubtitle + ", messageRecurrentOnBindOffTitle=" + this.messageRecurrentOnBindOffTitle + ", messageRecurrentOnBindOffSubtitle=" + this.messageRecurrentOnBindOffSubtitle + ", messageRecurrentOffBindOnTitle=" + this.messageRecurrentOffBindOnTitle + ", messageRecurrentOffBindOnSubtitle=" + this.messageRecurrentOffBindOnSubtitle + ", screenRecurrentOnBindOnTitle=" + this.screenRecurrentOnBindOnTitle + ", screenRecurrentOnBindOnText=" + this.screenRecurrentOnBindOnText + ", screenRecurrentOnBindOffTitle=" + this.screenRecurrentOnBindOffTitle + ", screenRecurrentOnBindOffText=" + this.screenRecurrentOnBindOffText + ", screenRecurrentOffBindOnTitle=" + this.screenRecurrentOffBindOnTitle + ", screenRecurrentOffBindOnText=" + this.screenRecurrentOffBindOnText + ", screenRecurrentOnSberpayTitle=" + this.screenRecurrentOnSberpayTitle + ", screenRecurrentOnSberpayText=" + this.screenRecurrentOnSberpayText + ", messageRecurrentOnSBPTitle=" + this.messageRecurrentOnSBPTitle + ", switchRecurrentOnSBPTitle=" + this.switchRecurrentOnSBPTitle + ", messageRecurrentOnSberPayTitle=" + this.messageRecurrentOnSberPayTitle + ", switchRecurrentOnSberPayTitle=" + this.switchRecurrentOnSberPayTitle + ')';
    }
}
