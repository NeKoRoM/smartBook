package com.kursx.smartbook.translation;

import android.view.View;
import com.json.mediationsdk.IronSourceSegment;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/translation/GenController;", "", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "<init>", "(Landroid/view/View;)V", "", "Lcom/kursx/smartbook/translation/GenController$Gender;", "genders", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V", "a", "()V", "Landroid/view/View;", "male", "female", "c", "neutral", "Gender", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class GenController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final View male;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final View female;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final View neutral;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/translation/GenController$Gender;", "", "", "index", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "Companion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Gender {
        F(0),
        N(1),
        M(2),
        NON(-1);


        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int index;

        /* JADX INFO: renamed from: j */
        private static final /* synthetic */ EnumEntries f119720j = EnumEntriesKt.m151454a(m110041a());

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/translation/GenController$Gender$Companion;", "", "<init>", "()V", "", IronSourceSegment.GENDER, "Lcom/kursx/smartbook/translation/GenController$Gender;", "a", "(Ljava/lang/String;)Lcom/kursx/smartbook/translation/GenController$Gender;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
            
                if (r3.equals(com.json.C13832nb.f102296q) == false) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
            
                if (r3.equals("m") == false) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
            
                if (r3.equals("женский род") == false) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
            
                if (r3.equals("f") == false) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
            
                if (r3.equals("мужской род") == false) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
            
                if (r3.equals("средний род") == false) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x0069, code lost:
            
                return com.kursx.smartbook.translation.GenController.Gender.f119716f;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
            
                return com.kursx.smartbook.translation.GenController.Gender.f119715d;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
            
                return com.kursx.smartbook.translation.GenController.Gender.f119717g;
             */
            /* JADX INFO: renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Gender m110043a(String gen) {
                Intrinsics.m151744j(gen, "gen");
                String strM108765d = StringExtensionsKt.m108765d(gen);
                int iHashCode = strM108765d.hashCode();
                if (iHashCode != -1649406954) {
                    if (iHashCode != -665650695) {
                        if (iHashCode != 102) {
                            if (iHashCode != 43290382) {
                                if (iHashCode != 109) {
                                    if (iHashCode == 110) {
                                    }
                                }
                            }
                            return Gender.NON;
                        }
                    }
                }
            }
        }

        Gender(int i3) {
            this.index = i3;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f119722a;

        static {
            int[] iArr = new int[Gender.values().length];
            try {
                iArr[Gender.M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Gender.F.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Gender.N.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f119722a = iArr;
        }
    }

    public GenController(View view) {
        Intrinsics.m151744j(view, "view");
        this.male = ViewExtensionsKt.m108791l(view, R.id.f119828t);
        this.female = ViewExtensionsKt.m108791l(view, R.id.f119826s);
        this.neutral = ViewExtensionsKt.m108791l(view, R.id.f119830u);
    }

    /* JADX INFO: renamed from: a */
    public final void m110039a() {
        ViewExtensionsKt.m108795p(this.male);
        ViewExtensionsKt.m108795p(this.female);
        ViewExtensionsKt.m108795p(this.neutral);
    }

    /* JADX INFO: renamed from: b */
    public final void m110040b(List genders) {
        Intrinsics.m151744j(genders, "genders");
        Iterator it = genders.iterator();
        while (it.hasNext()) {
            int i3 = WhenMappings.f119722a[((Gender) it.next()).ordinal()];
            if (i3 == 1) {
                ViewExtensionsKt.m108797r(this.male);
            } else if (i3 == 2) {
                ViewExtensionsKt.m108797r(this.female);
            } else if (i3 == 3) {
                ViewExtensionsKt.m108797r(this.neutral);
            }
        }
    }
}
