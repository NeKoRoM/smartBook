package androidx.compose.animation;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Immutable
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118 X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0001\u0017¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/animation/EnterTransition;", "", "<init>", "()V", "enter", "c", "(Landroidx/compose/animation/EnterTransition;)Landroidx/compose/animation/EnterTransition;", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/animation/TransitionData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/animation/TransitionData;", "data", "a", "Companion", "Landroidx/compose/animation/EnterTransitionImpl;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class EnterTransition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final EnterTransition f4565b = new EnterTransitionImpl(new TransitionData(null, null, null, null, false, null, 63, null));

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/animation/EnterTransition$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/EnterTransition;", "None", "Landroidx/compose/animation/EnterTransition;", "a", "()Landroidx/compose/animation/EnterTransition;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnterTransition m2936a() {
            return EnterTransition.f4565b;
        }
    }

    private EnterTransition() {
    }

    public /* synthetic */ EnterTransition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public abstract TransitionData mo2934b();

    /* JADX INFO: renamed from: c */
    public final EnterTransition m2935c(EnterTransition enter) {
        Fade fade = enter.mo2934b().getFade();
        if (fade == null) {
            fade = mo2934b().getFade();
        }
        Fade fade2 = fade;
        Slide slide = enter.mo2934b().getSlide();
        if (slide == null) {
            slide = mo2934b().getSlide();
        }
        Slide slide2 = slide;
        ChangeSize changeSize = enter.mo2934b().getChangeSize();
        if (changeSize == null) {
            changeSize = mo2934b().getChangeSize();
        }
        ChangeSize changeSize2 = changeSize;
        Scale scale = enter.mo2934b().getScale();
        if (scale == null) {
            scale = mo2934b().getScale();
        }
        return new EnterTransitionImpl(new TransitionData(fade2, slide2, changeSize2, scale, false, MapsKt.m151216u(mo2934b().getEffectsMap(), enter.mo2934b().getEffectsMap()), 16, null));
    }

    public boolean equals(Object other) {
        return (other instanceof EnterTransition) && Intrinsics.m151739e(((EnterTransition) other).mo2934b(), mo2934b());
    }

    public int hashCode() {
        return mo2934b().hashCode();
    }

    public String toString() {
        if (Intrinsics.m151739e(this, f4565b)) {
            return "EnterTransition.None";
        }
        TransitionData transitionDataMo2934b = mo2934b();
        StringBuilder sb = new StringBuilder();
        sb.append("EnterTransition: \nFade - ");
        Fade fade = transitionDataMo2934b.getFade();
        sb.append(fade != null ? fade.toString() : null);
        sb.append(",\nSlide - ");
        Slide slide = transitionDataMo2934b.getSlide();
        sb.append(slide != null ? slide.toString() : null);
        sb.append(",\nShrink - ");
        ChangeSize changeSize = transitionDataMo2934b.getChangeSize();
        sb.append(changeSize != null ? changeSize.toString() : null);
        sb.append(",\nScale - ");
        Scale scale = transitionDataMo2934b.getScale();
        sb.append(scale != null ? scale.toString() : null);
        return sb.toString();
    }
}
