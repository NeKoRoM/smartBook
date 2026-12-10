package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class FilterWord {
    private List<FilterWord> AlY;

    /* JADX INFO: renamed from: Sg */
    private String f65219Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private boolean f65220tN;

    public FilterWord() {
    }

    public FilterWord(String str, String str2) {
        this.YFl = str;
        this.f65219Sg = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.AlY == null) {
            this.AlY = new ArrayList();
        }
        this.AlY.add(filterWord);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof FilterWord)) {
            return false;
        }
        FilterWord filterWord = (FilterWord) obj;
        return filterWord.getId().equals(getId()) && filterWord.getName().equals(getName());
    }

    public String getId() {
        return this.YFl;
    }

    public boolean getIsSelected() {
        return this.f65220tN;
    }

    public String getName() {
        return this.f65219Sg;
    }

    public List<FilterWord> getOptions() {
        return this.AlY;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.AlY;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.YFl) || TextUtils.isEmpty(this.f65219Sg)) ? false : true;
    }

    public void setId(String str) {
        this.YFl = str;
    }

    public void setIsSelected(boolean z2) {
        this.f65220tN = z2;
    }

    public void setName(String str) {
        this.f65219Sg = str;
    }
}
