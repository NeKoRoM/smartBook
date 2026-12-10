package androidx.compose.p005ui.graphics.colorspace;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\" \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Landroidx/collection/MutableIntObjectMap;", "Landroidx/compose/ui/graphics/colorspace/Connector;", "a", "Landroidx/collection/MutableIntObjectMap;", "()Landroidx/collection/MutableIntObjectMap;", "Connectors", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConnectorKt {

    /* JADX INFO: renamed from: a */
    private static final MutableIntObjectMap f26795a;

    static {
        ColorSpaces colorSpaces = ColorSpaces.f26761a;
        int id = colorSpaces.m18310w().getId();
        int id2 = colorSpaces.m18310w().getId();
        RenderIntent.Companion companion = RenderIntent.INSTANCE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        f26795a = IntObjectMapKt.m2287d(id | (id2 << 6) | (companion.m18335b() << 12), Connector.INSTANCE.m18316c(colorSpaces.m18310w()), colorSpaces.m18310w().getId() | (colorSpaces.m18307t().getId() << 6) | (companion.m18335b() << 12), new Connector(colorSpaces.m18310w(), colorSpaces.m18307t(), companion.m18335b(), defaultConstructorMarker), colorSpaces.m18307t().getId() | (colorSpaces.m18310w().getId() << 6) | (companion.m18335b() << 12), new Connector(colorSpaces.m18307t(), colorSpaces.m18310w(), companion.m18335b(), defaultConstructorMarker));
    }

    /* JADX INFO: renamed from: a */
    public static final MutableIntObjectMap m18318a() {
        return f26795a;
    }
}
