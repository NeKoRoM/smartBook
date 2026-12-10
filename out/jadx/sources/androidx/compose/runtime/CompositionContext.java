package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH ¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u0019H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH ¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH ¢\u0006\u0004\b\"\u0010!J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#H ¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u001eH\u0010¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b)\u0010\rR\u0014\u0010-\u001a\u00020*8 X \u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8 X \u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020.8 X \u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0014\u00105\u001a\u00020.8 X \u0004¢\u0006\u0006\u001a\u0004\b4\u00100R\u0016\u00109\u001a\u0004\u0018\u0001068PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020:8 X \u0004¢\u0006\u0006\u001a\u0004\b>\u0010<¨\u0006@"}, m150671d2 = {"Landroidx/compose/runtime/CompositionContext;", "", "<init>", "()V", "Landroidx/compose/runtime/ControlledComposition;", "composition", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "m", "(Landroidx/compose/runtime/ControlledComposition;)V", "", "Landroidx/compose/runtime/tooling/CompositionData;", C13832nb.f102275Q, TtmlNode.TAG_P, "(Ljava/util/Set;)V", "Landroidx/compose/runtime/Composer;", "composer", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/runtime/Composer;)V", "t", "u", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "g", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "s", "c", "Landroidx/compose/runtime/MovableContentStateReference;", "reference", "l", "(Landroidx/compose/runtime/MovableContentStateReference;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MovableContentState;", "data", C13832nb.f102296q, "(Landroidx/compose/runtime/MovableContentStateReference;Landroidx/compose/runtime/MovableContentState;)V", "o", "(Landroidx/compose/runtime/MovableContentStateReference;)Landroidx/compose/runtime/MovableContentState;", "r", "", "h", "()I", "compoundHashKey", "", "e", "()Z", "collectingParameterInformation", "f", "collectingSourceInformation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "collectingCallByInformation", "Landroidx/compose/runtime/CompositionObserverHolder;", "j", "()Landroidx/compose/runtime/CompositionObserverHolder;", "observerHolder", "Lkotlin/coroutines/CoroutineContext;", "i", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", CampaignEx.JSON_KEY_AD_K, "recomposeCoroutineContext", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class CompositionContext {
    /* JADX INFO: renamed from: a */
    public abstract void mo15033a(ControlledComposition composition, Function2 content);

    /* JADX INFO: renamed from: b */
    public abstract void mo15034b(MovableContentStateReference reference);

    /* JADX INFO: renamed from: c */
    public void mo15035c() {
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo15036d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo15037e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo15038f();

    /* JADX INFO: renamed from: g */
    public PersistentCompositionLocalMap mo15039g() {
        return CompositionContextKt.f24675a;
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo15040h();

    /* JADX INFO: renamed from: i */
    public abstract CoroutineContext getEffectCoroutineContext();

    /* JADX INFO: renamed from: j */
    public CompositionObserverHolder mo15042j() {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public abstract CoroutineContext mo15043k();

    /* JADX INFO: renamed from: l */
    public abstract void mo15044l(MovableContentStateReference reference);

    /* JADX INFO: renamed from: m */
    public abstract void mo15045m(ControlledComposition composition);

    /* JADX INFO: renamed from: n */
    public abstract void mo15046n(MovableContentStateReference reference, MovableContentState data);

    /* JADX INFO: renamed from: o */
    public MovableContentState mo15047o(MovableContentStateReference reference) {
        return null;
    }

    /* JADX INFO: renamed from: p */
    public void mo15048p(Set table) {
    }

    /* JADX INFO: renamed from: q */
    public void mo15049q(Composer composer) {
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo15050r(ControlledComposition composition);

    /* JADX INFO: renamed from: s */
    public void mo15051s() {
    }

    /* JADX INFO: renamed from: t */
    public void mo15052t(Composer composer) {
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo15053u(ControlledComposition composition);
}
