package androidx.compose.runtime;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\u00020\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\rH&¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u00032\u001a\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u0019H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fH'¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H&¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010$J\u000f\u0010(\u001a\u00020\u0003H&¢\u0006\u0004\b(\u0010$J5\u0010-\u001a\u00028\u0000\"\u0004\b\u0000\u0010)2\b\u0010*\u001a\u0004\u0018\u00010\u00002\u0006\u0010,\u001a\u00020+2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H&¢\u0006\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0018\u0082\u0001\u00011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00062À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/Composition;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "l", "(Lkotlin/jvm/functions/Function2;)V", "", "", "values", "u", "(Ljava/util/Set;)V", "", "f", "(Ljava/util/Set;)Z", "block", "t", "(Lkotlin/jvm/functions/Function0;)V", "value", "a", "(Ljava/lang/Object;)V", "x", "s", "()Z", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "references", C13832nb.f102296q, "(Ljava/util/List;)V", "Landroidx/compose/runtime/MovableContentState;", "state", "c", "(Landroidx/compose/runtime/MovableContentState;)V", "v", "()V", "m", CampaignEx.JSON_KEY_AD_K, "z", "A", "R", "to", "", "groupIndex", "o", "(Landroidx/compose/runtime/ControlledComposition;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "w", "isComposing", "Landroidx/compose/runtime/CompositionImpl;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface ControlledComposition extends Composition {
    /* JADX INFO: renamed from: A */
    void mo15123A();

    /* JADX INFO: renamed from: a */
    void mo15128a(Object value);

    /* JADX INFO: renamed from: c */
    void mo15130c(MovableContentState state);

    /* JADX INFO: renamed from: f */
    boolean mo15131f(Set values);

    /* JADX INFO: renamed from: k */
    void mo15134k();

    /* JADX INFO: renamed from: l */
    void mo15135l(Function2 content);

    /* JADX INFO: renamed from: m */
    void mo15136m();

    /* JADX INFO: renamed from: n */
    void mo15137n(List references);

    /* JADX INFO: renamed from: o */
    Object mo15138o(ControlledComposition to, int groupIndex, Function0 block);

    /* JADX INFO: renamed from: s */
    boolean mo15139s();

    /* JADX INFO: renamed from: t */
    void mo15140t(Function0 block);

    /* JADX INFO: renamed from: u */
    void mo15141u(Set values);

    /* JADX INFO: renamed from: v */
    void mo15142v();

    /* JADX INFO: renamed from: w */
    boolean mo15143w();

    /* JADX INFO: renamed from: x */
    void mo15144x(Object value);

    /* JADX INFO: renamed from: z */
    void mo15145z();
}
