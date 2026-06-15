import {PlanType} from "../pages/CountryPage";

export interface EsimPackageData {
    country: string;
    planType: PlanType;
    packageDuration: number;
}

export const eSimPackageTestData : EsimPackageData = {
    country: "Japan",
    packageDuration: 7,
    planType: "Unlimited"
};