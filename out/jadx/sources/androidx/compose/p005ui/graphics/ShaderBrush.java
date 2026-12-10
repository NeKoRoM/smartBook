package androidx.compose.p005ui.graphics;

import android.graphics.Shader;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u001c\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/graphics/Brush;", "<init>", "()V", "Landroidx/compose/ui/geometry/Size;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "(J)Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Paint;", TtmlNode.TAG_P, "", "alpha", "", "a", "(JLandroidx/compose/ui/graphics/Paint;F)V", "Landroid/graphics/Shader;", "internalShader", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "createdSize", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class ShaderBrush extends Brush {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Shader internalShader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long createdSize;

    public ShaderBrush() {
        super(null);
        this.createdSize = Size.INSTANCE.m17542a();
    }

    @Override // androidx.compose.p005ui.graphics.Brush
    /* JADX INFO: renamed from: a */
    public final void mo17792a(long size, Paint p2, float alpha) {
        Shader shaderMo17800c = this.internalShader;
        if (shaderMo17800c == null || !Size.m17534f(this.createdSize, size)) {
            if (Size.m17539k(size)) {
                shaderMo17800c = null;
                this.internalShader = null;
                this.createdSize = Size.INSTANCE.m17542a();
            } else {
                shaderMo17800c = mo17800c(size);
                this.internalShader = shaderMo17800c;
                this.createdSize = size;
            }
        }
        long jMo17620b = p2.mo17620b();
        Color.Companion companion = Color.INSTANCE;
        if (!Color.m17828n(jMo17620b, companion.m17837a())) {
            p2.mo17628v(companion.m17837a());
        }
        if (!Intrinsics.m151739e(p2.mo17632z(), shaderMo17800c)) {
            p2.mo17616H(shaderMo17800c);
        }
        if (p2.mo17619a() == alpha) {
            return;
        }
        p2.mo17621c(alpha);
    }

    /* JADX INFO: renamed from: c */
    public abstract Shader mo17800c(long size);
}
