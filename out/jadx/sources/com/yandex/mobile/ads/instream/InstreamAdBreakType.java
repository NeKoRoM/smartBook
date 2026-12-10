package com.yandex.mobile.ads.instream;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/InstreamAdBreakType;", "", "()V", "INROLL", "", "MIDROLL", "PAUSEROLL", "POSTROLL", "PREROLL", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class InstreamAdBreakType {

    @NotNull
    public static final String INROLL = "inroll";

    @NotNull
    public static final InstreamAdBreakType INSTANCE = new InstreamAdBreakType();

    @NotNull
    public static final String MIDROLL = "midroll";

    @NotNull
    public static final String PAUSEROLL = "pauseroll";

    @NotNull
    public static final String POSTROLL = "postroll";

    @NotNull
    public static final String PREROLL = "preroll";

    private InstreamAdBreakType() {
    }
}
