from sum import sum_positive
import pytest

def test_sum_positive():
    assert sum_positive([1, 2, 3]) == 6
    assert sum_positive([0, 5, 10]) == 15

def test_negative():
    with pytest.raises(ValueError):
        sum_positive([1, -2, 3])