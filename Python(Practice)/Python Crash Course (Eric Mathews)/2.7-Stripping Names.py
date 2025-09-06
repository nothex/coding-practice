# Define a name with whitespace characters
name = "\t\n  John Doe  \n\t"

# Print the name with whitespace
print("Original Name with Whitespace:")
print(f"'{name}'")  # Single quotes help visualize spaces

# Using lstrip() to remove leading whitespace
print("\nUsing lstrip():")
print(f"'{name.lstrip()}'")

# Using rstrip() to remove trailing whitespace
print("\nUsing rstrip():")
print(f"'{name.rstrip()}'")

# Using strip() to remove both leading and trailing whitespace
print("\nUsing strip():")
print(f"'{name.strip()}'")
