package androidx.content.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface LazyStringList extends ProtocolStringList {
    Object getRaw(int i3);

    List getUnderlyingElements();

    LazyStringList getUnmodifiableView();

    /* JADX INFO: renamed from: t */
    void mo29799t(ByteString byteString);
}
