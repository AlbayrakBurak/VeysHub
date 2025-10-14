/**
 * Format number to Turkish locale (e.g., 15000 -> "15.000")
 */
export const formatTurkishNumber = (value: number | string | undefined | null): string => {
  if (value === undefined || value === null || value === '') {
    return '0';
  }
  
  const numValue = typeof value === 'string' ? parseFloat(value) : value;
  
  if (isNaN(numValue)) {
    return '0';
  }
  
  return new Intl.NumberFormat('tr-TR').format(numValue);
};

/**
 * Format currency with Turkish number format (e.g., 15000 -> "15.000 ₺")
 */
export const formatTurkishCurrency = (value: number | string | undefined | null): string => {
  const formattedNumber = formatTurkishNumber(value);
  return `${formattedNumber} ₺`;
};

/**
 * Format currency with negative sign for costs (e.g., 8000 -> "-8.000 ₺")
 */
export const formatTurkishCurrencyNegative = (value: number | string | undefined | null): string => {
  if (value === undefined || value === null || value === '') {
    return '0 ₺';
  }
  
  const numValue = typeof value === 'string' ? parseFloat(value) : value;
  
  if (isNaN(numValue)) {
    return '0 ₺';
  }
  
  const formattedNumber = new Intl.NumberFormat('tr-TR').format(Math.abs(numValue));
  return `-${formattedNumber} ₺`;
};

/**
 * Format currency with detail breakdown (e.g., 12000, 15000, 3000 -> "12.000 ₺ (+15.000 - 3.000)")
 */
export const formatTurkishCurrencyWithBreakdown = (
  total: number | string | undefined | null,
  positive: number | string | undefined | null,
  negative: number | string | undefined | null
): string => {
  const totalFormatted = formatTurkishCurrency(total);
  const positiveFormatted = formatTurkishNumber(positive);
  const negativeFormatted = formatTurkishNumber(negative);
  
  return `${totalFormatted} (+${positiveFormatted} - ${negativeFormatted})`;
};
