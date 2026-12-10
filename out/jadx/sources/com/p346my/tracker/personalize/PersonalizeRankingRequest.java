package com.p346my.tracker.personalize;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class PersonalizeRankingRequest extends PersonalizePlacementsRequest {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder extends PersonalizePlacementsRequest.Builder<PersonalizeRankingRequest> {
        Builder(String str) {
            super(str);
        }

        @Override // com.my.tracker.personalize.PersonalizePlacementsRequest.Builder
        public PersonalizeRankingRequest build() {
            return new PersonalizeRankingRequest(this.f130364b, this.f130363a, this.f130366d, this.f130365c);
        }
    }

    PersonalizeRankingRequest(List<String> list, String str, boolean z2, Map<String, String> map) {
        super(list, str, z2, map);
    }

    public static PersonalizePlacementsRequest.Builder<PersonalizeRankingRequest> newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.p346my.tracker.personalize.PersonalizeRequest
    /* JADX INFO: renamed from: a */
    String mo119131a() {
        return "/ranking";
    }
}
