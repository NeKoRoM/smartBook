package com.kursx.smartbook.server.oxford;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.shared.LanguagesSupport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordLanguages;", "Lcom/kursx/smartbook/shared/LanguagesSupport;", "<init>", "()V", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "a", "(Lcom/kursx/smartbook/entities/Direction;)Z", "", "", "Ljava/util/Set;", "getFromLanguages", "()Ljava/util/Set;", "fromLanguages", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "toLanguages", "c", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OxfordLanguages implements LanguagesSupport {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final Set f114861d = SetsKt.m151246i("en", "ar", "zh", "fa", "fr", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "el", "gu", "ha", "hi", "id", "xh", "zu", "it", "lv", "mr", "ms", "nso", "pt", "qu", "ro", "tn", "es", "sw", "ta", TtmlNode.TAG_TT, "te", "tpi", "tk", "ur", "tg", "ig", "ka");

    /* JADX INFO: renamed from: e */
    private static final Set f114862e = SetsKt.m151246i("en", "ar", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "el", "fa", "ha", "hi", "id", "ig", "it", "ka", "mr", "ms", "pt", "ro", "ru", "tg", "tn", TtmlNode.TAG_TT, "tpi", "tk", "xh", "yo", "es", "zh", "ur", "te");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Set fromLanguages = f114861d;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Set toLanguages = f114862e;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/server/oxford/OxfordLanguages$Companion;", "", "<init>", "()V", "", "", "toLangs", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m106370a() {
            return OxfordLanguages.f114862e;
        }
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: a */
    public boolean mo106362a(Direction direction) {
        Intrinsics.m151744j(direction, "direction");
        return Intrinsics.m151739e(direction.getFrom(), "en") || (Intrinsics.m151739e(direction.getTo(), "en") && f114861d.contains(direction.getFrom()));
    }

    @Override // com.kursx.smartbook.shared.LanguagesSupport
    /* JADX INFO: renamed from: b, reason: from getter */
    public Set getToLanguages() {
        return this.toLanguages;
    }
}
