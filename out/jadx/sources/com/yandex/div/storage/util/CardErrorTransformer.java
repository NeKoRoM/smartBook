package com.yandex.div.storage.util;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\u0007\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/storage/util/CardErrorTransformer;", "", "Lcom/yandex/div/storage/util/CardErrorTransformer$CardDetailedErrorException;", "cardError", "", "a", "(Lcom/yandex/div/storage/util/CardErrorTransformer$CardDetailedErrorException;)Z", "CardDetailedErrorException", "Composite", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface CardErrorTransformer {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00060\u0001j\u0002`\u0002BY\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/storage/util/CardErrorTransformer$CardDetailedErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "cardId", PglCryptUtils.KEY_MESSAGE, "", "cause", "templateId", "", "details", "groupId", "Lorg/json/JSONObject;", TtmlNode.TAG_METADATA, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lorg/json/JSONObject;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "getTemplateId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/Map;", "getDetails", "()Ljava/util/Map;", "f", "g", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class CardDetailedErrorException extends Exception {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String cardId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String templateId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Map details;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String groupId;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final JSONObject metadata;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardDetailedErrorException(String cardId, String str, Throwable th, String str2, Map details, String groupId, JSONObject jSONObject) {
            super(str, th);
            Intrinsics.m151744j(cardId, "cardId");
            Intrinsics.m151744j(details, "details");
            Intrinsics.m151744j(groupId, "groupId");
            this.cardId = cardId;
            this.templateId = str2;
            this.details = details;
            this.groupId = groupId;
            this.metadata = jSONObject;
        }

        public /* synthetic */ CardDetailedErrorException(String str, String str2, Throwable th, String str3, Map map, String str4, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i3 & 4) != 0 ? null : th, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? MapsKt.m151206k() : map, str4, jSONObject);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCardId() {
            return this.cardId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final JSONObject getMetadata() {
            return this.metadata;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/storage/util/CardErrorTransformer$Composite;", "Lcom/yandex/div/storage/util/CardErrorTransformer;", "", "transformers", "<init>", "([Lcom/yandex/div/storage/util/CardErrorTransformer;)V", "Lcom/yandex/div/storage/util/CardErrorTransformer$CardDetailedErrorException;", "cardError", "", "a", "(Lcom/yandex/div/storage/util/CardErrorTransformer$CardDetailedErrorException;)Z", "[Lcom/yandex/div/storage/util/CardErrorTransformer;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Composite implements CardErrorTransformer {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final CardErrorTransformer[] transformers;

        public Composite(CardErrorTransformer... transformers) {
            Intrinsics.m151744j(transformers, "transformers");
            this.transformers = transformers;
        }

        @Override // com.yandex.div.storage.util.CardErrorTransformer
        /* JADX INFO: renamed from: a */
        public boolean mo124347a(CardDetailedErrorException cardError) {
            Intrinsics.m151744j(cardError, "cardError");
            for (CardErrorTransformer cardErrorTransformer : this.transformers) {
                if (cardErrorTransformer.mo124347a(cardError)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo124347a(CardDetailedErrorException cardError);
}
