package androidx.compose.runtime;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\u000f\u001a\u00020\f\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00012,\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0012\u001a\u00020\f2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u0012\u0004\b\u001f\u0010 \u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006!"}, m150671d2 = {"Landroidx/compose/runtime/Updater;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Landroidx/compose/runtime/Composer;", "composer", "a", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;", "V", "value", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V", "", "f", "(Landroidx/compose/runtime/Composer;)Ljava/lang/String;", "", "c", "(Landroidx/compose/runtime/Composer;)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;)Z", "Landroidx/compose/runtime/Composer;", "getComposer$annotations", "()V", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
public final class Updater<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Composer composer;

    /* JADX INFO: renamed from: a */
    public static Composer m15873a(Composer composer) {
        return composer;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m15874b(Composer composer, Object obj) {
        return (obj instanceof Updater) && Intrinsics.m151739e(composer, ((Updater) obj).getComposer());
    }

    /* JADX INFO: renamed from: c */
    public static int m15875c(Composer composer) {
        return composer.hashCode();
    }

    /* JADX INFO: renamed from: d */
    public static final void m15876d(Composer composer, final Function1 function1) {
        if (composer.mo14943x()) {
            composer.mo14922c(Unit.f175455a, new Function2<T, Unit, Unit>() { // from class: androidx.compose.runtime.Updater$init$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m15880b(Object obj, Unit unit) {
                    function1.invoke(obj);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m15880b(obj, (Unit) obj2);
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m15877e(Composer composer, Object obj, Function2 function2) {
        if (composer.mo14943x() || !Intrinsics.m151739e(composer.mo14909L(), obj)) {
            composer.mo14902E(obj);
            composer.mo14922c(obj, function2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m15878f(Composer composer) {
        return "Updater(composer=" + composer + ')';
    }

    public boolean equals(Object obj) {
        return m15874b(this.composer, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ Composer getComposer() {
        return this.composer;
    }

    public int hashCode() {
        return m15875c(this.composer);
    }

    public String toString() {
        return m15878f(this.composer);
    }
}
