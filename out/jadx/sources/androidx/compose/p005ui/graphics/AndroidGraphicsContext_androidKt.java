package androidx.compose.p005ui.graphics;

import android.view.ViewGroup;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Landroid/view/ViewGroup;", "layerContainer", "Landroidx/compose/ui/graphics/GraphicsContext;", "a", "(Landroid/view/ViewGroup;)Landroidx/compose/ui/graphics/GraphicsContext;", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidGraphicsContext_androidKt {
    /* JADX INFO: renamed from: a */
    public static final GraphicsContext m17598a(ViewGroup viewGroup) {
        return new AndroidGraphicsContext(viewGroup);
    }
}
