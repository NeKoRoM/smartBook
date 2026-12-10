package io.ktor.http;

import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.util.StringValuesBuilderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/http/HeadersBuilder;", "Lio/ktor/util/StringValuesBuilderImpl;", "", "size", "<init>", "(I)V", "Lio/ktor/http/Headers;", TtmlNode.TAG_P, "()Lio/ktor/http/Headers;", "", "name", "", C13832nb.f102296q, "(Ljava/lang/String;)V", "value", "o", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HeadersBuilder extends StringValuesBuilderImpl {
    public HeadersBuilder(int i3) {
        super(true, i3);
    }

    public /* synthetic */ HeadersBuilder(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 8 : i3);
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    /* JADX INFO: renamed from: n */
    protected void mo146977n(String name) {
        Intrinsics.m151744j(name, "name");
        super.mo146977n(name);
        HttpHeaders.f167841a.m147000a(name);
    }

    @Override // io.ktor.util.StringValuesBuilderImpl
    /* JADX INFO: renamed from: o */
    protected void mo146978o(String value) {
        Intrinsics.m151744j(value, "value");
        super.mo146978o(value);
        HttpHeaders.f167841a.m147001b(value);
    }

    /* JADX INFO: renamed from: p */
    public Headers m146979p() {
        return new HeadersImpl(getValues());
    }
}
