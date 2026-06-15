import { expect, Page } from '@playwright/test';
import { locatorId } from '../setup/locatorId';

export type PlanType = 'Unlimited' | 'Classic';

export class CountryPage {

    private readonly page: Page;

    constructor(page: Page) {
        this.page = page;
    }

    async selectPlanType(planType: PlanType): Promise<void> {
        const locatorMap = {
            Unlimited: locatorId.dataTabUnlimited,
            Classic: locatorId.dataTabStandard
        };

        const planTab = this.page.locator(locatorMap[planType]);
        await expect(planTab).toBeVisible();
        await planTab.click();
    }

    async selectPackageByDuration(duration: number): Promise<void> {

        const packageButton = this.page.getByRole('button', {
            name: new RegExp(`${duration}\\s*days`, 'i')
        });

        await packageButton.scrollIntoViewIfNeeded();
        await expect(packageButton).toBeVisible();
        await packageButton.click();
    }

    async getPackagePrice(duration: number): Promise<string> {

        const packageButton = this.page.getByRole('button', {
            name: new RegExp(`${duration}\\s*days`, 'i')
        });

        await expect(packageButton).toBeVisible();
        const priceLocator = packageButton.locator(locatorId.packagePrice);
        return await priceLocator.innerText();
    }

    async getBuyNowPrice(): Promise<string> {
        const buyNowButton = this.page.locator(locatorId.buyNowButton);
        await expect(buyNowButton).toBeVisible();

        const buyNowPrice = this.page
            .locator(locatorId.cartNavigationContainer)
            .locator(locatorId.buyPriceAmount);
        await expect(buyNowPrice).toBeVisible();

        return await buyNowPrice.innerText();
    }

    async verifyPriceMatchesBuyNowPrice(
        duration: number
    ): Promise<void> {
        const packagePrice = await this.getPackagePrice(duration);
        const buyNowPrice = await this.getBuyNowPrice();

        expect(packagePrice).toBe(buyNowPrice);
    }

}