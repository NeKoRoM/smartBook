package com.kursx.smartbook.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u000f\u0010\u001cR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/common/UserDto;", "", "", "id", "", "email", "subscription", "purchases", "subscriptionEnd", "", "confirmed", "sharing", "hasPassword", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)V", "a", "Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "c", "g", "e", "h", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Z", "()Z", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UserDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Integer id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String email;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String subscription;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String purchases;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String subscriptionEnd;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Boolean confirmed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String sharing;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean hasPassword;

    public UserDto(Integer num, String str, String str2, String str3, String str4, Boolean bool, String str5, boolean z2) {
        this.id = num;
        this.email = str;
        this.subscription = str2;
        this.purchases = str3;
        this.subscriptionEnd = str4;
        this.confirmed = bool;
        this.sharing = str5;
        this.hasPassword = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getConfirmed() {
        return this.confirmed;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getHasPassword() {
        return this.hasPassword;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPurchases() {
        return this.purchases;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSharing() {
        return this.sharing;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSubscription() {
        return this.subscription;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSubscriptionEnd() {
        return this.subscriptionEnd;
    }
}
