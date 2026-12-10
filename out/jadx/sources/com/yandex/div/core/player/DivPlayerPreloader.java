package com.yandex.div.core.player;

import com.yandex.div.core.DivPreloader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\bJ\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/player/DivPlayerPreloader;", "", "", "Landroid/net/Uri;", "src", "Lcom/yandex/div/core/DivPreloader$PreloadReference;", "a", "(Ljava/util/List;)Lcom/yandex/div/core/DivPreloader$PreloadReference;", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface DivPlayerPreloader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f132203a;

    /* JADX INFO: renamed from: b */
    public static final DivPlayerPreloader f132202b = new DivPlayerPreloader() { // from class: com.yandex.div.core.player.DivPlayerPreloader$Companion$STUB$1
        @Override // com.yandex.div.core.player.DivPlayerPreloader
        /* JADX INFO: renamed from: a */
        public DivPreloader.PreloadReference mo120533a(List src) {
            Intrinsics.m151744j(src, "src");
            return DivPreloader.PreloadReference.INSTANCE.m120055c();
        }
    };

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/player/DivPlayerPreloader$Companion;", "", "()V", "STUB", "Lcom/yandex/div/core/player/DivPlayerPreloader;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f132203a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: a */
    DivPreloader.PreloadReference mo120533a(List src);
}
