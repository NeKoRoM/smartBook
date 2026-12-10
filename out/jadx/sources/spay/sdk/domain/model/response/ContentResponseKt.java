package spay.sdk.domain.model.response;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m150671d2 = {"success", "", "", "SPaySDK_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ContentResponseKt {
    public static final boolean success(int i3) {
        return 200 <= i3 && i3 < 400;
    }
}
