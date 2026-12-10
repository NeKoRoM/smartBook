package androidx.compose.p005ui.text.style;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u000b\u001a'\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m150671d2 = {"", "i1", "i2", "i3", "e", "(III)I", "mask", "f", "(I)I", "g", "h", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LineBreak_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m23376e(int i3, int i4, int i5) {
        return i3 | (i4 << 8) | (i5 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final int m23377f(int i3) {
        return i3 & 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final int m23378g(int i3) {
        return (i3 >> 8) & 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final int m23379h(int i3) {
        return (i3 >> 16) & 255;
    }
}
