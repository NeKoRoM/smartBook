package org.jetbrains.compose.resources.plural;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralCategory;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public enum PluralCategory {
    ZERO,
    ONE,
    TWO,
    FEW,
    MANY,
    OTHER;


    /* JADX INFO: renamed from: k */
    private static final /* synthetic */ EnumEntries f186206k = EnumEntriesKt.m151454a(m163732a());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lorg/jetbrains/compose/resources/plural/PluralCategory$Companion;", "", "<init>", "()V", "", "name", "Lorg/jetbrains/compose/resources/plural/PluralCategory;", "a", "(Ljava/lang/String;)Lorg/jetbrains/compose/resources/plural/PluralCategory;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final PluralCategory m163734a(String name) {
            Object next;
            Intrinsics.m151744j(name, "name");
            Iterator<E> it = PluralCategory.m163733b().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (StringsKt.m157954A(((PluralCategory) next).name(), name, true)) {
                    return (PluralCategory) next;
                }
            }
            next = null;
            return (PluralCategory) next;
        }
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m163733b() {
        return f186206k;
    }
}
