package com.p346my.tracker.personalize;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class PersonalizeItemRequest extends PersonalizePlacementsRequest {

    public static final class Builder extends PersonalizePlacementsRequest.Builder<PersonalizeItemRequest> {
        Builder(String str) {
            super(str);
        }

        @Override // com.my.tracker.personalize.PersonalizePlacementsRequest.Builder
        public PersonalizeItemRequest build() {
            return new PersonalizeItemRequest(this.f130364b, this.f130363a, this.f130366d, this.f130365c);
        }
    }

    PersonalizeItemRequest(List<String> list, String str, boolean z2, Map<String, String> map) {
        super(list, str, z2, map);
    }

    public static PersonalizePlacementsRequest.Builder<PersonalizeItemRequest> newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.p346my.tracker.personalize.PersonalizeRequest
    /* JADX INFO: renamed from: a */
    String mo119131a() {
        return "/item";
    }
}
