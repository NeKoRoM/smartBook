package com.kursx.smartbook.common;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.kursx.smartbook.common.FileExtension, still in use, count: 1, list:
  (r0v0 com.kursx.smartbook.common.FileExtension) from 0x009b: FILLED_NEW_ARRAY 
  (r0v0 com.kursx.smartbook.common.FileExtension)
  (r2v2 com.kursx.smartbook.common.FileExtension)
  (r5v2 com.kursx.smartbook.common.FileExtension)
  (r11v2 com.kursx.smartbook.common.FileExtension)
  (r9v1 com.kursx.smartbook.common.FileExtension)
  (r7v1 com.kursx.smartbook.common.FileExtension)
  (r14v2 com.kursx.smartbook.common.FileExtension)
 A[WRAPPED] elemType: com.kursx.smartbook.common.FileExtension
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/common/FileExtension;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "Companion", "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileExtension {
    SB(".sb"),
    SBT(".sbt"),
    SB2(".sb2"),
    FB2(".fb2"),
    ZIP(".zip"),
    TXT(".txt"),
    JPG(".jpg"),
    EPUB(".epub"),
    TTF(".ttf"),
    PDF(".pdf"),
    BACKUP(".sbackup");


    /* JADX INFO: renamed from: d */
    private static final FileExtension[] f107062d;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String value;

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ EnumEntries f107075r = EnumEntriesKt.m151454a(m101042a());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/common/FileExtension$Companion;", "", "<init>", "()V", "", "Lcom/kursx/smartbook/common/FileExtension;", "IMPORT_FILES_FORMATS", "[Lcom/kursx/smartbook/common/FileExtension;", "a", "()[Lcom/kursx/smartbook/common/FileExtension;", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final FileExtension[] m101045a() {
            return FileExtension.f107062d;
        }
    }

    static {
        f107062d = new FileExtension[]{new FileExtension(".sb"), new FileExtension(".sb2"), new FileExtension(".fb2"), fileExtension, new FileExtension(".txt"), new FileExtension(".zip"), new FileExtension(".ttf")};
    }

    private FileExtension(String str) {
        super(str, i);
        this.value = str;
    }

    public static FileExtension valueOf(String str) {
        return (FileExtension) Enum.valueOf(FileExtension.class, str);
    }

    public static FileExtension[] values() {
        return (FileExtension[]) f107074q.clone();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
