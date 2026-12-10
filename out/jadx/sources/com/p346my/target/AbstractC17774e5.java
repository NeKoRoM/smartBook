package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: renamed from: com.my.target.e5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17774e5 {
    protected int height;

    @NonNull
    protected final String url;

    @Nullable
    private Object valueT;
    protected int width;

    public AbstractC17774e5(String str) {
        this.url = str;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC17774e5 abstractC17774e5 = (AbstractC17774e5) obj;
        return this.width == abstractC17774e5.width && this.height == abstractC17774e5.height && this.url.equals(abstractC17774e5.url) && Objects.equals(this.valueT, abstractC17774e5.valueT);
    }

    @Nullable
    public Object getData() {
        return this.valueT;
    }

    public int getHeight() {
        return this.height;
    }

    @NonNull
    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(this.url);
    }

    public void setData(@Nullable Object obj) {
        this.valueT = obj;
    }

    public void setHeight(int i3) {
        this.height = i3;
    }

    public void setWidth(int i3) {
        this.width = i3;
    }
}
