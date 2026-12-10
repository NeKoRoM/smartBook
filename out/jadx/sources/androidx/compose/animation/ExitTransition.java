package androidx.compose.animation;

import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Immutable
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118 X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0001\u0017¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/animation/ExitTransition;", "", "<init>", "()V", "exit", "c", "(Landroidx/compose/animation/ExitTransition;)Landroidx/compose/animation/ExitTransition;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "Landroidx/compose/animation/TransitionData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/animation/TransitionData;", "data", "a", "Companion", "Landroidx/compose/animation/ExitTransitionImpl;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class ExitTransition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final ExitTransition f4568b = new ExitTransitionImpl(new TransitionData(null, null, null, null, false, null, 63, null));

    /* JADX INFO: renamed from: c */
    private static final ExitTransition f4569c = new ExitTransitionImpl(new TransitionData(null, null, null, null, true, null, 47, null));

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/animation/ExitTransition$Companion;", "", "<init>", "()V", "Landroidx/compose/animation/ExitTransition;", "None", "Landroidx/compose/animation/ExitTransition;", "a", "()Landroidx/compose/animation/ExitTransition;", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ExitTransition m2940a() {
            return ExitTransition.f4568b;
        }
    }

    private ExitTransition() {
    }

    public /* synthetic */ ExitTransition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public abstract TransitionData mo2938b();

    /* JADX INFO: renamed from: c */
    public final ExitTransition m2939c(ExitTransition exit) {
        Fade fade = exit.mo2938b().getFade();
        if (fade == null) {
            fade = mo2938b().getFade();
        }
        Fade fade2 = fade;
        Slide slide = exit.mo2938b().getSlide();
        if (slide == null) {
            slide = mo2938b().getSlide();
        }
        Slide slide2 = slide;
        ChangeSize changeSize = exit.mo2938b().getChangeSize();
        if (changeSize == null) {
            changeSize = mo2938b().getChangeSize();
        }
        ChangeSize changeSize2 = changeSize;
        Scale scale = exit.mo2938b().getScale();
        if (scale == null) {
            scale = mo2938b().getScale();
        }
        return new ExitTransitionImpl(new TransitionData(fade2, slide2, changeSize2, scale, exit.mo2938b().getHold() || mo2938b().getHold(), MapsKt.m151216u(mo2938b().getEffectsMap(), exit.mo2938b().getEffectsMap())));
    }

    public boolean equals(Object other) {
        return (other instanceof ExitTransition) && Intrinsics.m151739e(((ExitTransition) other).mo2938b(), mo2938b());
    }

    public int hashCode() {
        return mo2938b().hashCode();
    }

    public String toString() {
        if (Intrinsics.m151739e(this, f4568b)) {
            return "ExitTransition.None";
        }
        if (Intrinsics.m151739e(this, f4569c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        TransitionData transitionDataMo2938b = mo2938b();
        StringBuilder sb = new StringBuilder();
        sb.append("ExitTransition: \nFade - ");
        Fade fade = transitionDataMo2938b.getFade();
        sb.append(fade != null ? fade.toString() : null);
        sb.append(",\nSlide - ");
        Slide slide = transitionDataMo2938b.getSlide();
        sb.append(slide != null ? slide.toString() : null);
        sb.append(",\nShrink - ");
        ChangeSize changeSize = transitionDataMo2938b.getChangeSize();
        sb.append(changeSize != null ? changeSize.toString() : null);
        sb.append(",\nScale - ");
        Scale scale = transitionDataMo2938b.getScale();
        sb.append(scale != null ? scale.toString() : null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(transitionDataMo2938b.getHold());
        return sb.toString();
    }
}
