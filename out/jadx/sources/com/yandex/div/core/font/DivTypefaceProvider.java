package com.yandex.div.core.font;

import android.graphics.Typeface;
import android.os.Build;
import com.yandex.div.core.annotations.PublicApi;

/* JADX INFO: loaded from: classes12.dex */
@PublicApi
public interface DivTypefaceProvider {

    /* JADX INFO: renamed from: b */
    public static final DivTypefaceProvider f132175b = new DivTypefaceProvider() { // from class: com.yandex.div.core.font.DivTypefaceProvider.1
        @Override // com.yandex.div.core.font.DivTypefaceProvider
        public Typeface getBold() {
            return null;
        }

        @Override // com.yandex.div.core.font.DivTypefaceProvider
        public Typeface getLight() {
            return null;
        }

        @Override // com.yandex.div.core.font.DivTypefaceProvider
        public Typeface getMedium() {
            return null;
        }

        @Override // com.yandex.div.core.font.DivTypefaceProvider
        public Typeface getRegular() {
            return null;
        }

        @Override // com.yandex.div.core.font.DivTypefaceProvider
        public Typeface getTypefaceFor(int i3) {
            return Build.VERSION.SDK_INT >= 28 ? Typeface.create(Typeface.DEFAULT, i3, false) : AbstractC18886a.m120513b(this, i3);
        }
    };

    Typeface getBold();

    Typeface getLight();

    Typeface getMedium();

    Typeface getRegular();

    Typeface getTypefaceFor(int i3);
}
