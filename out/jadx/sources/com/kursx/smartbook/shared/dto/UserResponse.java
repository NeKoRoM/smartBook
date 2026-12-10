package com.kursx.smartbook.shared.dto;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 42\u00020\u0001:\u000254Be\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eBi\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010 \u001a\u0004\b!\u0010#R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\"\u0012\u0004\b'\u0010 \u001a\u0004\b&\u0010#R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u0012\u0004\b)\u0010 \u001a\u0004\b(\u0010#R\"\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\"\u0012\u0004\b+\u0010 \u001a\u0004\b*\u0010#R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b/\u0010 \u001a\u0004\b\u001b\u0010.R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\"\u0012\u0004\b0\u0010 \u001a\u0004\b,\u0010#R \u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u00101\u0012\u0004\b3\u0010 \u001a\u0004\b%\u00102¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/UserResponse;", "", "", "id", "", "email", "subscription", "purchases", "subscriptionEnd", "", "confirmed", "sharing", "hasPassword", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Z)V", "seen0", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kursx/smartbook/shared/dto/UserResponse;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Integer;", "getId$annotations", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "getEmail$annotations", "c", "g", "getSubscription$annotations", "e", "getPurchases$annotations", "h", "getSubscriptionEnd$annotations", "f", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getConfirmed$annotations", "getSharing$annotations", "Z", "()Z", "getHasPassword$annotations", "Companion", "$serializer", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Serializable
public final class UserResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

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

    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/UserResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kursx/smartbook/shared/dto/UserResponse;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer<UserResponse> serializer() {
            return UserResponse$$serializer.f118101a;
        }
    }

    public /* synthetic */ UserResponse(int i3, Integer num, String str, String str2, String str3, String str4, Boolean bool, String str5, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i3 & 1) == 0) {
            this.id = null;
        } else {
            this.id = num;
        }
        if ((i3 & 2) == 0) {
            this.email = null;
        } else {
            this.email = str;
        }
        if ((i3 & 4) == 0) {
            this.subscription = null;
        } else {
            this.subscription = str2;
        }
        if ((i3 & 8) == 0) {
            this.purchases = null;
        } else {
            this.purchases = str3;
        }
        if ((i3 & 16) == 0) {
            this.subscriptionEnd = null;
        } else {
            this.subscriptionEnd = str4;
        }
        if ((i3 & 32) == 0) {
            this.confirmed = null;
        } else {
            this.confirmed = bool;
        }
        if ((i3 & 64) == 0) {
            this.sharing = null;
        } else {
            this.sharing = str5;
        }
        if ((i3 & 128) == 0) {
            this.hasPassword = false;
        } else {
            this.hasPassword = z2;
        }
    }

    public UserResponse(Integer num, String str, String str2, String str3, String str4, Boolean bool, String str5, boolean z2) {
        this.id = num;
        this.email = str;
        this.subscription = str2;
        this.purchases = str3;
        this.subscriptionEnd = str4;
        this.confirmed = bool;
        this.sharing = str5;
        this.hasPassword = z2;
    }

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ void m108667i(UserResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.mo160002q(serialDesc, 0) || self.id != null) {
            output.mo160009y(serialDesc, 0, IntSerializer.f182680a, self.id);
        }
        if (output.mo160002q(serialDesc, 1) || self.email != null) {
            output.mo160009y(serialDesc, 1, StringSerializer.f182747a, self.email);
        }
        if (output.mo160002q(serialDesc, 2) || self.subscription != null) {
            output.mo160009y(serialDesc, 2, StringSerializer.f182747a, self.subscription);
        }
        if (output.mo160002q(serialDesc, 3) || self.purchases != null) {
            output.mo160009y(serialDesc, 3, StringSerializer.f182747a, self.purchases);
        }
        if (output.mo160002q(serialDesc, 4) || self.subscriptionEnd != null) {
            output.mo160009y(serialDesc, 4, StringSerializer.f182747a, self.subscriptionEnd);
        }
        if (output.mo160002q(serialDesc, 5) || self.confirmed != null) {
            output.mo160009y(serialDesc, 5, BooleanSerializer.f182624a, self.confirmed);
        }
        if (output.mo160002q(serialDesc, 6) || self.sharing != null) {
            output.mo160009y(serialDesc, 6, StringSerializer.f182747a, self.sharing);
        }
        if (output.mo160002q(serialDesc, 7) || self.hasPassword) {
            output.mo160000o(serialDesc, 7, self.hasPassword);
        }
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
