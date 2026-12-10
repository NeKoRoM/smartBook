package androidx.compose.p005ui.text.font;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.text.font.AndroidFontLoader", m151441f = "AndroidFontLoader.android.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA, 58}, m151443m = "awaitLoad")
final class AndroidFontLoader$awaitLoad$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f30091l;

    /* JADX INFO: renamed from: m */
    Object f30092m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f30093n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AndroidFontLoader f30094o;

    /* JADX INFO: renamed from: p */
    int f30095p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidFontLoader$awaitLoad$1(AndroidFontLoader androidFontLoader, Continuation continuation) {
        super(continuation);
        this.f30094o = androidFontLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f30093n = obj;
        this.f30095p |= Integer.MIN_VALUE;
        return this.f30094o.mo22745b(null, this);
    }
}
