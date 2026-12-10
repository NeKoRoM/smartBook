package com.kursx.smartbook.server.google;

import com.json.C12918ad;
import com.kursx.smartbook.entities.Direction;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u0000 \u00062&\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001:\u0001\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver;", "Lkotlin/Function3;", "", "Lcom/kursx/smartbook/entities/Direction;", "Lkotlin/coroutines/Continuation;", "", "t8", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface GoogleJsonTranslationReceiver extends Function3<String, Direction, Continuation<? super String>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: t8, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f114767a;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/server/google/GoogleJsonTranslationReceiver$Companion;", "", "<init>", "()V", "", "language", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", "", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "Languages", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f114767a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Set Languages = SetsKt.m151246i("az", "ay", "sq", "am", "en", "ar", "hy", "as", "af", "bm", "eu", "be", ScarConstants.BN_SIGNAL_KEY, "my", "bg", "bs", "bho", "cy", "hu", "vi", "haw", "gl", "el", "ka", "gn", "gu", "da", "doi", "zu", "iw", "ig", "yi", "ilo", "id", "ga", "is", "es", "it", "yo", "kk", "kn", DownloadCommon.DOWNLOAD_REPORT_CANCEL, "qu", "ky", "zh-TW", "zh-CN", "gom", "ko", "co", "xh", DownloadCommon.DOWNLOAD_REPORT_HOST, "kri", "ku", "ckb", "km", "lo", "la", "lv", BidResponsed.KEY_LN, "lt", "lg", "lb", "mai", "mk", "mg", "ms", "ml", "dv", C12918ad.f95402I0, "mi", "mr", "mni-Mtei", "lus", "mn", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "ne", "nl", "no", "or", "om", "pa", "fa", "pl", "pt", "pt-PT", "ps", "rw", "ro", "ru", "sm", "sa", "ceb", "nso", "sr", "st", "si", C12918ad.f95476o0, "sk", "sl", "so", "sw", "su", "tg", "th", "ta", TtmlNode.TAG_TT, "te", "ti", "ts", "tr", "tk", "uz", "ug", "uk", "ur", "tl", "fi", "fr", "fy", "ha", "hi", "hmn", "hr", "ak", "ny", "cs", "sv", "sn", "gd", "ee", "eo", "et", "jw", "ja");

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Set m106303a() {
            return Languages;
        }

        /* JADX INFO: renamed from: b */
        public final String m106304b(String language) {
            Intrinsics.m151744j(language, "language");
            int iHashCode = language.hashCode();
            if (iHashCode == -1368887422) {
                return !language.equals("mni_mtei") ? language : "mni-Mtei";
            }
            if (iHashCode == 3404) {
                return !language.equals("jv") ? language : "jw";
            }
            if (iHashCode == 3588) {
                return !language.equals("pt") ? language : "pt-PT";
            }
            if (iHashCode == 3886) {
                return !language.equals("zh") ? language : "zh-CN";
            }
            if (iHashCode != 3738161) {
                return (iHashCode == 106984555 && language.equals("pt_br")) ? "pt" : language;
            }
            return !language.equals("zhtw") ? language : "zh-TW";
        }
    }
}
