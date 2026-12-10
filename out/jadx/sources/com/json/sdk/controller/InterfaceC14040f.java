package com.json.sdk.controller;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/sdk/controller/f;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC14040f {

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.f$a, reason: from toString */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0003B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001f\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m150671d2 = {"Lcom/ironsource/sdk/controller/f$a;", "", "", "a", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, b.MSG_ID, "params", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lorg/json/JSONObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lorg/json/JSONObject;", "<init>", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class CallbackToNative {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String msgId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        private final JSONObject params;

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.f$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/sdk/controller/f$a$a;", "", "", "jsonStr", "Lcom/ironsource/sdk/controller/f$a;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* JADX INFO: renamed from: a */
            public final CallbackToNative m97974a(@NotNull String jsonStr) throws JSONException {
                Intrinsics.m151744j(jsonStr, "jsonStr");
                JSONObject jSONObject = new JSONObject(jsonStr);
                String id = jSONObject.getString(b.MSG_ID);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                Intrinsics.m151743i(id, "id");
                return new CallbackToNative(id, jSONObjectOptJSONObject);
            }
        }

        public CallbackToNative(@NotNull String msgId, @Nullable JSONObject jSONObject) {
            Intrinsics.m151744j(msgId, "msgId");
            this.msgId = msgId;
            this.params = jSONObject;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ CallbackToNative m97967a(CallbackToNative callbackToNative, String str, JSONObject jSONObject, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = callbackToNative.msgId;
            }
            if ((i3 & 2) != 0) {
                jSONObject = callbackToNative.params;
            }
            return callbackToNative.m97969a(str, jSONObject);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final CallbackToNative m97968a(@NotNull String str) throws JSONException {
            return INSTANCE.m97974a(str);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final CallbackToNative m97969a(@NotNull String msgId, @Nullable JSONObject params) {
            Intrinsics.m151744j(msgId, "msgId");
            return new CallbackToNative(msgId, params);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMsgId() {
            return this.msgId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final JSONObject getParams() {
            return this.params;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final String m97972c() {
            return this.msgId;
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final JSONObject m97973d() {
            return this.params;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallbackToNative)) {
                return false;
            }
            CallbackToNative callbackToNative = (CallbackToNative) other;
            return Intrinsics.m151739e(this.msgId, callbackToNative.msgId) && Intrinsics.m151739e(this.params, callbackToNative.params);
        }

        public int hashCode() {
            int iHashCode = this.msgId.hashCode() * 31;
            JSONObject jSONObject = this.params;
            return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        @NotNull
        public String toString() {
            return "CallbackToNative(msgId=" + this.msgId + ", params=" + this.params + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.f$b */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/sdk/controller/f$b;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "MSG_ID", "c", "AD_ID", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "PARAMS", "e", "SUCCESS", "f", "REASON", "g", "COMMAND", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final b f103166a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String MSG_ID = "msgId";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String AD_ID = "adId";

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final String PARAMS = "params";

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final String SUCCESS = "success";

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final String REASON = "reason";

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final String COMMAND = "command";

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.f$c, reason: from toString */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\t\u001a\u00020\u0002HÆ\u0003J\t\u0010\n\u001a\u00020\u0002HÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÆ\u0003J'\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\t\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/sdk/controller/f$c;", "", "", "h", "other", "", "equals", "", "hashCode", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lorg/json/JSONObject;", "c", b.AD_ID, b.COMMAND, "params", "toString", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "e", "Lorg/json/JSONObject;", "g", "()Lorg/json/JSONObject;", "f", "(Ljava/lang/String;)V", b.MSG_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class MessageToController {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String adId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final String command;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final JSONObject params;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        private String msgId;

        public MessageToController(@NotNull String adId, @NotNull String command, @NotNull JSONObject params) {
            Intrinsics.m151744j(adId, "adId");
            Intrinsics.m151744j(command, "command");
            Intrinsics.m151744j(params, "params");
            this.adId = adId;
            this.command = command;
            this.params = params;
            String string = UUID.randomUUID().toString();
            Intrinsics.m151743i(string, "randomUUID().toString()");
            this.msgId = string;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ MessageToController m97975a(MessageToController messageToController, String str, String str2, JSONObject jSONObject, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = messageToController.adId;
            }
            if ((i3 & 2) != 0) {
                str2 = messageToController.command;
            }
            if ((i3 & 4) != 0) {
                jSONObject = messageToController.params;
            }
            return messageToController.m97976a(str, str2, jSONObject);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final MessageToController m97976a(@NotNull String adId, @NotNull String command, @NotNull JSONObject params) {
            Intrinsics.m151744j(adId, "adId");
            Intrinsics.m151744j(command, "command");
            Intrinsics.m151744j(params, "params");
            return new MessageToController(adId, command, params);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAdId() {
            return this.adId;
        }

        /* JADX INFO: renamed from: a */
        public final void m97978a(@NotNull String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.msgId = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCommand() {
            return this.command;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final JSONObject getParams() {
            return this.params;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final String m97981d() {
            return this.adId;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final String m97982e() {
            return this.command;
        }

        public boolean equals(@Nullable Object other) {
            MessageToController messageToController = other instanceof MessageToController ? (MessageToController) other : null;
            if (messageToController == null) {
                return false;
            }
            if (this == messageToController) {
                return true;
            }
            return Intrinsics.m151739e(this.msgId, messageToController.msgId) && Intrinsics.m151739e(this.adId, messageToController.adId) && Intrinsics.m151739e(this.command, messageToController.command) && Intrinsics.m151739e(this.params.toString(), messageToController.params.toString());
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getMsgId() {
            return this.msgId;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final JSONObject m97984g() {
            return this.params;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final String m97985h() {
            String string = new JSONObject().put(b.MSG_ID, this.msgId).put(b.AD_ID, this.adId).put("params", this.params).toString();
            Intrinsics.m151743i(string, "JSONObject()\n          .…ms)\n          .toString()");
            return string;
        }

        public int hashCode() {
            return super.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageToController(adId=" + this.adId + ", command=" + this.command + ", params=" + this.params + ')';
        }
    }
}
