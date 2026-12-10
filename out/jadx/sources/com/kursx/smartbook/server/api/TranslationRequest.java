package com.kursx.smartbook.server.api;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/server/api/TranslationRequest;", "", "", "", "text", "context", "certificate", "premiumAndSubscription", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/List;", "getText", "()Ljava/util/List;", "Ljava/lang/String;", "getContext", "()Ljava/lang/String;", "getCertificate", "getPremiumAndSubscription", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslationRequest {

    @SerializedName("c")
    @NotNull
    private final String certificate;

    @SerializedName("context")
    @Nullable
    private final String context;

    @SerializedName(CampaignEx.JSON_KEY_AD_Q)
    @NotNull
    private final String premiumAndSubscription;

    @SerializedName("text")
    @NotNull
    private final List<String> text;

    public TranslationRequest(List text, String str, String certificate, String premiumAndSubscription) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(certificate, "certificate");
        Intrinsics.m151744j(premiumAndSubscription, "premiumAndSubscription");
        this.text = text;
        this.context = str;
        this.certificate = certificate;
        this.premiumAndSubscription = premiumAndSubscription;
    }
}
