package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface LazyStringList extends ProtocolStringList {
    ByteString getByteString(int i3);

    List getUnderlyingElements();

    LazyStringList getUnmodifiableView();

    /* JADX INFO: renamed from: r1 */
    void mo155971r1(ByteString byteString);
}
