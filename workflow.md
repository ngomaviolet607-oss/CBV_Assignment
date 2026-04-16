# How to Change Expression Format

## Infix to Postfix (like A + B)

Steps:
1. Read from left to right
2. If letter or number → write it down
3. If ( → put it aside
4. If ) → take from aside until you find (
5. If math sign (+ - * /) → take old signs first, then put new one aside
6. Done → take everything from aside

## Infix to Prefix (like + A B)

Steps:
1. Flip the expression backwards
2. Change ( to ) and ) to (
3. Do the same as "Infix to Postfix"
4. Flip the answer backwards

## Example: (A+B)*C

- Postfix: AB+C*
- Prefix: *+ABC