package org.apache.commons.p422io.function;

import java.util.function.BiFunction;
import java.util.stream.BaseStream;
import java.util.stream.Stream;
import org.apache.commons.p422io.IOExceptionList;

/* JADX INFO: loaded from: classes9.dex */
final class IOStreamAdapter<T> extends IOBaseStreamAdapter<T, IOStream<T>, Stream<T>> implements IOStream<T> {
    private IOStreamAdapter(Stream stream) {
        super(stream);
    }

    /* JADX INFO: renamed from: a */
    static IOStream m162535a(Stream stream) {
        return stream != null ? new IOStreamAdapter(stream) : AbstractC25541j0.m162582c();
    }

    @Override // org.apache.commons.p422io.function.IOStream
    /* JADX INFO: renamed from: N0 */
    public /* synthetic */ void mo162534N0(IOConsumer iOConsumer, BiFunction biFunction) throws IOExceptionList {
        AbstractC25541j0.m162580a(this, iOConsumer, biFunction);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    /* JADX INFO: renamed from: X */
    public /* bridge */ /* synthetic */ IOBaseStream mo162525X(BaseStream baseStream) {
        return m162536b(AbstractC25533f0.m162573a(baseStream));
    }

    /* JADX INFO: renamed from: b */
    public IOStream m162536b(Stream stream) {
        return mo162523C() == stream ? this : m162535a(stream);
    }
}
