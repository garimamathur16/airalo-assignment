import { expect, Locator, Page } from '@playwright/test';
import { locatorId } from '../setup/locatorId';
import {BasePage} from "./BasePage";

export class HomePage extends BasePage {

    constructor(page: Page) {
        super(page);
    }

    async navigate(): Promise<void> {
        await this.page.goto("/");
    }

    async searchCountry(country: string): Promise<void> {
        await this.page.locator(locatorId.searchInput).fill(country);
    }

    async selectCountry(country: string): Promise<void> {

        const countryLocator = this.page
            .locator(locatorId.countryListItem)
            .filter({ hasText: country });

        await expect(countryLocator).toBeVisible();

        await countryLocator.click();
    }
}